package com.SpringBoot.HospitalManagement.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class PostAppointmentDto {
    private Long patientId;
    private Long doctorId;
    private Long hospitalId;
    private LocalDate date;
    private LocalTime startTime;
}
