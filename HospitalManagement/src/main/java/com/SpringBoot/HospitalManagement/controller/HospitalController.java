package com.SpringBoot.HospitalManagement.controller;

import com.SpringBoot.HospitalManagement.dto.HospitalDto;
import com.SpringBoot.HospitalManagement.entity.PatientEntity;
import com.SpringBoot.HospitalManagement.entity.enums.City;
import com.SpringBoot.HospitalManagement.repository.PatientRespository;
import com.SpringBoot.HospitalManagement.service.serviceImpl.HospitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/hospitals")
public class HospitalController {

    private final HospitalService hospitalService;
    private final PatientRespository patientRespository;
    private PatientEntity patientEntity;

    @GetMapping
    public ResponseEntity<List<HospitalDto>> getHospitals(@RequestParam(required = false) City city){
        if(city==null){
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String email = auth.getName();
            patientEntity = patientRespository.findCityByPatientEmail(email);
            City defaultCity = patientEntity.getCity();
            List<HospitalDto> hospitalDtos = hospitalService.findByCity(defaultCity);
            return ResponseEntity.status(HttpStatus.OK).body(hospitalDtos);
        }else{
            List<HospitalDto> hospitalDtos = hospitalService.findByCity(city);
            return ResponseEntity.status(HttpStatus.OK).body(hospitalDtos);
        }
    }

    @GetMapping("/allHospitals")
    public ResponseEntity<Page<HospitalDto>> getAllHospitals(@PageableDefault(page = 0, size = 10) Pageable pageable){
        Page<HospitalDto> hospitalDtos = hospitalService.findAll(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(hospitalDtos);
    }

}
