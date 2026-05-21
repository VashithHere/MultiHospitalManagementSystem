package com.SpringBoot.HospitalManagement.dto;

import com.SpringBoot.HospitalManagement.entity.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminSignUpDto {
    private String userName;
    private String password;
    private String name;
    private int age;
    private String phoneNo;
    private Role role;
}
