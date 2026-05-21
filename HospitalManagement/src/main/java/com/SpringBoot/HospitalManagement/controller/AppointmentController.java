package com.SpringBoot.HospitalManagement.controller;

import com.SpringBoot.HospitalManagement.dto.AppointmentDto;
import com.SpringBoot.HospitalManagement.dto.PostAppointmentDto;
import com.SpringBoot.HospitalManagement.dto.SlotDto;
import com.SpringBoot.HospitalManagement.service.serviceImpl.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<AppointmentDto> bookAppointment(@RequestBody PostAppointmentDto postAppointmentDto){
        AppointmentDto appointmentDto = appointmentService.bookAppointment(postAppointmentDto);
        return ResponseEntity.status(HttpStatus.OK).body(appointmentDto);
    }

    @GetMapping("/doctor/{doctorId}/hospital/{hospitalId}/getSlot")
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<List<SlotDto>> getSlots(@PathVariable(name = "doctorId") Long doctorId, @PathVariable(name = "hospitalId") Long hospitalId){
        List<SlotDto> slotDtos = appointmentService.getSlots(doctorId,hospitalId, LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(slotDtos);
    }



    @GetMapping("/patients/{patientId}")
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<List<AppointmentDto>> findAllAppointmentsById(@PathVariable(name = "patientId") Long id){
        List<AppointmentDto> appointmentDtos = appointmentService.findAllAppointmentsById(id);
        return ResponseEntity.status(HttpStatus.OK).body(appointmentDtos);
    }

    @GetMapping("/{appointmentId}/")
    @PreAuthorize("hasRole('PATIENT'),hasRole('DOCTOR')")

    public ResponseEntity<AppointmentDto> findAppointmentById(@PathVariable(name = "patientId")Long patientId,
                                                              @PathVariable(name = "appointmentId") Long appointmentId){
        AppointmentDto appointmentDto = appointmentService.findById(patientId,appointmentId);
        return ResponseEntity.status(HttpStatus.OK).body(appointmentDto);
    }

//    @DeleteMapping("")

}
