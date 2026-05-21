package com.SpringBoot.HospitalManagement.entity;

import com.SpringBoot.HospitalManagement.entity.enums.City;
import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import com.SpringBoot.HospitalManagement.entity.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.security.SecurityPermission;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentEntity {


    //Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;

    //Owning side mapping
    @ManyToOne
    @JoinColumn(name = "patientId", nullable = false)
    private PatientEntity patientEntity;
    @ManyToOne
    @JoinColumn(name = "doctorId", nullable = false)
    private DoctorEntity doctorEntity;
    @ManyToOne
    @JoinColumn(name = "hospitalId", nullable = false)
    private HospitalEntity hospitalEntity;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Specialization specialization;
    private LocalDate localDate;
    private LocalTime startTime;
    private LocalTime endTime;
    @Enumerated(EnumType.STRING)
    private City city;


}
