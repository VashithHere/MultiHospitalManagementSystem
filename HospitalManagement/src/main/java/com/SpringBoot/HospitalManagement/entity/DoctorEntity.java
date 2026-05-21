package com.SpringBoot.HospitalManagement.entity;

import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorEntity {

    //Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;
    @Column(nullable = false, length = 50)
    private String doctorName;
    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private Specialization specialization;
    @Column(name = "startTime")
    private LocalTime startTime;
    @Column(name = "endTime")
    private LocalTime endTime;

    //Owning side Mapping
    @ManyToOne
    @JoinColumn(name = "hospitalId", nullable = false)
    private HospitalEntity hospitalEntity;
    @ManyToOne
    @JoinColumn(name = "deptId", nullable = false)
    private DeptEntity deptEntity;

    //BiDirectional Mapping
    @OneToMany(mappedBy = "doctorEntity", cascade = CascadeType.ALL)
    private List<AppointmentEntity> appointmentEntityList;

}
