package com.SpringBoot.HospitalManagement.dto;

import com.SpringBoot.HospitalManagement.entity.enums.City;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class PatientDto {

    private Long id;
    private String name;
    private  int age;
    private String phoneNo;
    private String email;
    private City city;
    private Long AppointmentsBooked;

}
