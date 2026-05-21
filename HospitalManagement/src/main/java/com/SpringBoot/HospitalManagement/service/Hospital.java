package com.SpringBoot.HospitalManagement.service;

import com.SpringBoot.HospitalManagement.dto.HospitalDto;
import com.SpringBoot.HospitalManagement.entity.HospitalEntity;
import com.SpringBoot.HospitalManagement.entity.enums.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface Hospital {
    List<HospitalDto> findByCity(City city);

    Page<HospitalDto> findAll(Pageable pageable);
}
