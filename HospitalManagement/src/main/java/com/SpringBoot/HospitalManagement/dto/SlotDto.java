package com.SpringBoot.HospitalManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalTime;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class SlotDto {

    private LocalTime startTime;
    private LocalTime endTime;
}
