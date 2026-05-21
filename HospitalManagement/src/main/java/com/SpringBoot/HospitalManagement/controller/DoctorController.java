package com.SpringBoot.HospitalManagement.controller;

import com.SpringBoot.HospitalManagement.dto.DoctorDto;
import com.SpringBoot.HospitalManagement.entity.DoctorEntity;
import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import com.SpringBoot.HospitalManagement.repository.HospitalRepository;
import com.SpringBoot.HospitalManagement.service.serviceImpl.DoctorService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping("/{hospitalId}")
    public ResponseEntity<List<DoctorDto>> getDoctorsByHospital(@PathVariable(name = "hospitalId") long id,
                                                                @RequestParam(required = false) Specialization specialization){
        if(specialization==null){
            List<DoctorDto> doctorDtos = doctorService.findDoctorByHospitalId(id);
            return ResponseEntity.status(HttpStatus.OK).body(doctorDtos);
        }else{
            List<DoctorDto> doctorDtos = doctorService.findDoctorByHospitalAndSpecialization(id,specialization);
            return ResponseEntity.status(HttpStatus.OK).body(doctorDtos);
        }
    }

    @GetMapping("{hospitalName}/name")
    public ResponseEntity<List<DoctorDto>> getDoctorsByHospitalName(@PathVariable(name = "hospitalName") String hName,
                                                                    @RequestParam(required = false)Specialization specialization){
        if(specialization==null){
            List<DoctorDto> doctorDtos = doctorService.findDoctorByHospitalName(hName);
            return ResponseEntity.status(HttpStatus.OK).body(doctorDtos);
        }else{
            List<DoctorDto> doctorDtos = doctorService.findDoctorByHospitalNameAndSpecialization(hName, specialization);
            return ResponseEntity.status(HttpStatus.OK).body(doctorDtos);
        }
    }


}
