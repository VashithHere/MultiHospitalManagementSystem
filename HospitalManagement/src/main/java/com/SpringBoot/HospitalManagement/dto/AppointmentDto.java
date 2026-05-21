package com.SpringBoot.HospitalManagement.dto;

import com.SpringBoot.HospitalManagement.entity.enums.City;
import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import com.SpringBoot.HospitalManagement.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class AppointmentDto {

    private long id;
    private String PatientName;
    private String DoctorName;
    private String HospitalName;
    private Status status;
    private Specialization specialization;
    private LocalDate date;
    private LocalTime startTime;
    private City city;
}
