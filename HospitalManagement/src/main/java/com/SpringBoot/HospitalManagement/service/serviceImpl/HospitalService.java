package com.SpringBoot.HospitalManagement.service.serviceImpl;

import com.SpringBoot.HospitalManagement.dto.HospitalDto;
import com.SpringBoot.HospitalManagement.entity.HospitalEntity;
import com.SpringBoot.HospitalManagement.entity.enums.City;
import com.SpringBoot.HospitalManagement.exception.ResourceNotFoundException;
import com.SpringBoot.HospitalManagement.repository.HospitalRepository;
import com.SpringBoot.HospitalManagement.service.Hospital;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HospitalService implements Hospital {

    private final HospitalRepository hospitalRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<HospitalDto> findByCity(City city) {
        List<HospitalEntity> hospitalEntities = hospitalRepository.findByLocation(city);
        return hospitalEntities
                .stream()
                .map(hospital-> modelMapper.map(hospital,HospitalDto.class))
                .toList();
    }

    @Override
    public Page<HospitalDto> findAll(Pageable pageable) {
        Page<HospitalEntity> hospitalEntities = hospitalRepository.findAll(pageable);
        return hospitalEntities
//                .stream()
                .map(hospitalEntity -> modelMapper.map(hospitalEntity,HospitalDto.class));
    }
}
