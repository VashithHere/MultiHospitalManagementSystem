package com.SpringBoot.HospitalManagement.dto;

import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoctorSignUpDto {

    private String name;
    private Specialization specialization;
    private Long hospitalId;
    private Long doctorId;
    private String userName;
    private String password;
}
