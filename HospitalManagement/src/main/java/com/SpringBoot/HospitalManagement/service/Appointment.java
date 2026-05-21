package com.SpringBoot.HospitalManagement.service;

import com.SpringBoot.HospitalManagement.dto.AppointmentDto;
import com.SpringBoot.HospitalManagement.dto.PostAppointmentDto;
import com.SpringBoot.HospitalManagement.dto.SlotDto;

import java.time.LocalDate;
import java.util.List;

public interface Appointment {
    AppointmentDto findById(Long patientId, Long appointmentId);
    AppointmentDto bookAppointment(PostAppointmentDto postAppointmentDto);
    List<AppointmentDto> findAllAppointmentsById(Long id);

    List<SlotDto> getSlots(Long doctorId, Long hospitalId, LocalDate date);
}
