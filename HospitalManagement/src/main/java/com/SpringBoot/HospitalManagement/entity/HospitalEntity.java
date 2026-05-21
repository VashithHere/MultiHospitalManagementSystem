package com.SpringBoot.HospitalManagement.entity;

import com.SpringBoot.HospitalManagement.entity.enums.City;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class HospitalEntity {

    //Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hospitalId;
    @Column(unique = true,nullable = false)
    private String hospitalName;
    @Column(length = 10)
    private String hPhoneNo;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private City location;

    //Bidirectional Mapping
    @OneToMany(mappedBy = "hospitalEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DoctorEntity> doctorEntityList;
    @OneToMany(mappedBy = "hospitalEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DeptEntity> deptEntityList;
    @OneToMany(mappedBy = "hospitalEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AppointmentEntity> appointmentEntities;
}
