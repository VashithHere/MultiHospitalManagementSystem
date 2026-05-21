package com.SpringBoot.HospitalManagement.service;

import com.SpringBoot.HospitalManagement.dto.AuthDto;
import com.SpringBoot.HospitalManagement.dto.LogInDto;
import com.SpringBoot.HospitalManagement.dto.PatientDto;
import com.SpringBoot.HospitalManagement.dto.PatientSignUpDto;
import jakarta.servlet.http.HttpServletRequest;

public interface Auth {

    //*******************STATEFUL*******************************
    public PatientDto patientSignUp(PatientSignUpDto signUpDto, HttpServletRequest request);

    public String logIn(LogInDto logInDto, HttpServletRequest request);

}
