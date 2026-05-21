package com.SpringBoot.HospitalManagement.controller;

import com.SpringBoot.HospitalManagement.dto.AuthDto;
import com.SpringBoot.HospitalManagement.dto.LogInDto;
import com.SpringBoot.HospitalManagement.dto.PatientDto;
import com.SpringBoot.HospitalManagement.dto.PatientSignUpDto;
import com.SpringBoot.HospitalManagement.service.Auth;
import com.SpringBoot.HospitalManagement.service.serviceImpl.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

//    ******************THIS IS USED FOR SESSION********************
    private final AuthService authService;

    @PostMapping("/signup/patient")
    public ResponseEntity<PatientDto> signUp(@RequestBody PatientSignUpDto signup, HttpServletRequest request){
        PatientDto patientDto = authService.patientSignUp(signup,request);
        return ResponseEntity.status(HttpStatus.CREATED).body(patientDto);
    }

    @PostMapping("/login/patient")
    public ResponseEntity<String> logIn(@RequestBody LogInDto logInDto, HttpServletRequest request){
        String msg = authService.logIn(logInDto, request);
        return ResponseEntity.status(HttpStatus.FOUND).body(msg);
    }

    //   **********************STATELESS*********************
//    private final AuthService authService;
//    @PostMapping("/signup/patient")
//    public ResponseEntity<AuthDto> signUp(@RequestBody PatientSignUpDto signup){
//        AuthDto authDto = authService.jwtSignUp(signup);
//        return ResponseEntity.status(HttpStatus.CREATED).body(authDto);
//    }
//
//    @PostMapping("/login/patient")
//    public ResponseEntity<AuthDto>  login(@RequestBody LogInDto logInDto){
//        AuthDto authDto = authService.jwtLogIn(logInDto);
//        return ResponseEntity.status(HttpStatus.FOUND).body(authDto);
//    }


}
