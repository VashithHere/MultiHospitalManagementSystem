package com.SpringBoot.HospitalManagement.entity;

import com.SpringBoot.HospitalManagement.entity.enums.City;
import com.SpringBoot.HospitalManagement.entity.enums.Role;
import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.User;

import java.util.List;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientEntity {

    //Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;
    @Column(nullable = false, length = 50)
    private String patientName;
    private Long AppointmentsBooked;
    @Column(nullable = false,name = "email")
    private String patientEmail;
    @Column(nullable = false,name = "age")
    private int patientAge;
    @Column(nullable = false,name = "phoneNo")
    private String patientPhoneNo;
    @Column(name = "city", nullable = false)
    @Enumerated(EnumType.STRING)
    private City city;

    //Bidirectional Mapping
    @OneToMany(mappedBy = "patientEntity", cascade = CascadeType.ALL)
    private List<AppointmentEntity> appointmentEntityList;

    @OneToOne
    @JoinColumn(name = "userId")
    private UserEntity userEntity;
}
