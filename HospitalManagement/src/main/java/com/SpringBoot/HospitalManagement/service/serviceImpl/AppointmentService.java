package com.SpringBoot.HospitalManagement.service.serviceImpl;

import com.SpringBoot.HospitalManagement.dto.AppointmentDto;
import com.SpringBoot.HospitalManagement.dto.PostAppointmentDto;
import com.SpringBoot.HospitalManagement.dto.SlotDto;
import com.SpringBoot.HospitalManagement.entity.AppointmentEntity;
import com.SpringBoot.HospitalManagement.entity.DoctorEntity;
import com.SpringBoot.HospitalManagement.entity.HospitalEntity;
import com.SpringBoot.HospitalManagement.entity.PatientEntity;
import com.SpringBoot.HospitalManagement.entity.enums.Status;
import com.SpringBoot.HospitalManagement.exception.ResourceNotFoundException;
import com.SpringBoot.HospitalManagement.repository.AppointmentRepository;
import com.SpringBoot.HospitalManagement.repository.DoctorRepository;
import com.SpringBoot.HospitalManagement.repository.HospitalRepository;
import com.SpringBoot.HospitalManagement.repository.PatientRespository;
import com.SpringBoot.HospitalManagement.service.Appointment;
import jakarta.transaction.Transactional;
import lombok.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService implements Appointment {

    private final AppointmentRepository appointmentRepository;
    private final ModelMapper modelMapper;
    private final PatientRespository patientRespository;
    private final HospitalRepository hospitalRepository;
    private final DoctorRepository doctorRepository;

    @Override
    @Transactional
    public AppointmentDto bookAppointment(PostAppointmentDto postAppointmentDto) {

        PatientEntity patientEntity = patientRespository.findById(postAppointmentDto.getPatientId())
                .orElseThrow(()->new ResourceNotFoundException("Patient not found with id: "+postAppointmentDto.getPatientId()));

        HospitalEntity hospitalEntity = hospitalRepository.findById(postAppointmentDto.getHospitalId())
                .orElseThrow(()->new ResourceNotFoundException("Hospital not found with id: "+postAppointmentDto.getHospitalId()));

        DoctorEntity doctorEntity = doctorRepository.findById(postAppointmentDto.getDoctorId())
                .orElseThrow(()->new ResourceNotFoundException("Doctor not found with id: "+postAppointmentDto.getDoctorId()));

        if (!doctorEntity.getHospitalEntity().getHospitalId().equals(postAppointmentDto.getHospitalId())){
            throw new IllegalArgumentException("No doctor found with id "+postAppointmentDto.getDoctorId()+" for selected Hospital.");
        }

        if(postAppointmentDto.getStartTime().isBefore(doctorEntity.getStartTime())
                ||postAppointmentDto.getStartTime().plusMinutes(30).isAfter(doctorEntity.getEndTime())){
            throw new ResourceNotFoundException("Invalid time slots");
        }

        boolean booked = appointmentRepository
                .existsByDoctorEntity_DoctorIdAndHospitalEntity_HospitalIdAndLocalDateAndStartTime(doctorEntity.getDoctorId()
                        ,hospitalEntity.getHospitalId(),postAppointmentDto.getDate(),postAppointmentDto.getStartTime());

        if(booked){
            throw new ResourceNotFoundException("Slot already booked at "+postAppointmentDto.getStartTime());
        }

        AppointmentEntity appointmentEntity = AppointmentEntity
                .builder()
                .doctorEntity(doctorEntity)
                .patientEntity(patientEntity)
                .hospitalEntity(hospitalEntity)
                .status(Status.BOOKED)
                .specialization(doctorEntity.getSpecialization())
                .city(hospitalEntity.getLocation())
                .localDate(postAppointmentDto.getDate())
                .startTime(postAppointmentDto.getStartTime())
                .endTime(postAppointmentDto.getStartTime().plusMinutes(30))
                .build();

        AppointmentEntity savedAppointment = appointmentRepository.save(appointmentEntity);
        if(patientEntity.getAppointmentsBooked()==null){
            patientEntity.setAppointmentsBooked(1L);
        }else{
            patientEntity.setAppointmentsBooked(patientEntity.getAppointmentsBooked()+1L);
        }

        return modelMapper.map(savedAppointment, AppointmentDto.class);
    }

    @Override
    public List<AppointmentDto> findAllAppointmentsById(Long id) {
        List<AppointmentEntity> appointmentEntities = appointmentRepository.findAllAppointmentsByPatientId(id);
        return appointmentEntities
                .stream()
                .map(appointmentEntity -> modelMapper.map(appointmentEntity,AppointmentDto.class))
                .toList();
    }

    @Override
    public List<SlotDto> getSlots(Long doctorId, Long hospitalId, LocalDate date) {
        //THIS IS FOR GETTING DOCTORENTITY
        DoctorEntity doctorEntity = doctorRepository.findBydoctorIdAndHospitalEntity_HospitalId(doctorId,hospitalId)
                .orElseThrow(()->new ResourceNotFoundException("Resource not found with doctorId: "+doctorId));

        LocalTime startTime = doctorEntity.getStartTime();
        LocalTime endTime = doctorEntity.getEndTime();

        //GENERATES ALL SLOTS
        List<SlotDto> slotDtos = new ArrayList<>();
        while(startTime.isBefore(endTime)){
            LocalTime slotEnd = startTime.plusMinutes(30);
            slotDtos.add(new SlotDto(startTime,slotEnd));
            startTime = slotEnd;
        }

        //GET ALL APPOINTMENTS WITH DOCTORID, HOSPITALID, DATE
        List<AppointmentEntity> appointmentEntities = appointmentRepository
                .findByDoctorEntity_DoctorIdAndHospitalEntity_HospitalIdAndLocalDate(doctorId,hospitalId,date);

        //GET STARTTIME OF ALL BOOKED APPOINTMENTS IN SET
        Status status = Status.BOOKED;
        Set<LocalTime> bookedAppointments = appointmentEntities
                .stream()
                .filter(appointmentEntity -> status.equals(appointmentEntity.getStatus()))
                .map(appointmentEntity -> appointmentEntity.getStartTime())
                .collect(Collectors.toSet());

        //RETURN SLOTS WHICH ARE NOT BOOKED
        return slotDtos.stream()
                .filter(slotDto -> !bookedAppointments.contains(slotDto.getStartTime()))
                .toList();
    }

    @Override
    public AppointmentDto findById(Long patientId, Long appointmentId) {
        AppointmentEntity appointmentEntity = appointmentRepository.findByAppointmentId(patientId,appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + appointmentId));
        return modelMapper.map(appointmentEntity, AppointmentDto.class);
    }




}
