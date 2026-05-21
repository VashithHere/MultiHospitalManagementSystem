package com.SpringBoot.HospitalManagement.dto;

import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class DoctorDto {

    private long id;
    private String name;
    private Specialization specialization;

}
