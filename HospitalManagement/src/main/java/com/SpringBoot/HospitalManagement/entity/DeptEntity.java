package com.SpringBoot.HospitalManagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
public class DeptEntity {

    //Fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long deptId;
    @Column(nullable = false, length = 50)
    private String deptName;

    //Owning side Mapping
    @ManyToOne
    @JoinColumn(name = "hospitalId", nullable = false)
    private HospitalEntity hospitalEntity;

    //Bidirectional Mapping
    @OneToMany(mappedBy = "deptEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DoctorEntity> doctorEntityList;
}
