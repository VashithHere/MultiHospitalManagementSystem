package com.SpringBoot.HospitalManagement.service.serviceImpl;

import com.SpringBoot.HospitalManagement.dto.DoctorDto;
import com.SpringBoot.HospitalManagement.entity.DoctorEntity;
import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import com.SpringBoot.HospitalManagement.repository.DoctorRepository;
import com.SpringBoot.HospitalManagement.service.Doctor;
import lombok.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService implements Doctor {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<DoctorDto> findDoctorByHospitalId(Long id) {
        List<DoctorEntity> doctorEntities = doctorRepository.findDoctorByHospitalId(id);
        return doctorEntities
                .stream()
                .map(doctorEntity -> modelMapper.map(doctorEntity,DoctorDto.class))
                .toList();
    }

    @Override
    public List<DoctorDto> findDoctorByHospitalAndSpecialization(Long id, Specialization specialization) {
        List<DoctorEntity> doctorEntities = doctorRepository.findBySpecializationAndHospitalId(id,specialization);
        return doctorEntities
                .stream()
                .map(doctorEntity -> modelMapper.map(doctorEntity,DoctorDto.class))
                .toList();
    }

    @Override
    public List<DoctorDto> findDoctorByHospitalName(String hName) {
        List<DoctorEntity> doctorEntities = doctorRepository.findDoctorByHospitalName(hName);
        return doctorEntities
                .stream()
                .map(doctorEntity -> modelMapper.map(doctorEntity,DoctorDto.class))
                .toList();

    }

    @Override
    public List<DoctorDto> findDoctorByHospitalNameAndSpecialization(String hName, Specialization specialization) {
        List<DoctorEntity> doctorEntities = doctorRepository.findDoctorByHospitalNameAndSpecialization(hName,specialization);
        return doctorEntities
                .stream()
                .map(doctorEntity -> modelMapper.map(doctorEntity,DoctorDto.class))
                .toList();
    }


}
