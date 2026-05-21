package com.SpringBoot.HospitalManagement.repository;

import com.SpringBoot.HospitalManagement.entity.PatientEntity;
import com.SpringBoot.HospitalManagement.entity.enums.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRespository extends JpaRepository<PatientEntity, Long> {
    Optional<PatientEntity> findByPatientEmail(String email);

    PatientEntity findCityByPatientEmail(String email);

//    @Query("SELECT P FROM PatientEntity P WHERE P.patientEmail = :email")
    boolean existsByPatientEmail(String email);

}
