package com.SpringBoot.HospitalManagement.repository;

import com.SpringBoot.HospitalManagement.entity.DoctorEntity;
import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.print.Doc;
import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {

    @Query("SELECT P FROM DoctorEntity P WHERE P.hospitalEntity.hospitalId = :id")
    List<DoctorEntity> findDoctorByHospitalId(@Param("id") Long id);

    @Query("SELECT P FROM DoctorEntity P WHERE P.hospitalEntity.hospitalId = :id AND P.specialization = :specialization")
    List<DoctorEntity> findBySpecializationAndHospitalId(@Param("id")Long id, @Param("specialization") Specialization specialization);

    @Query("SELECT P FROM DoctorEntity P WHERE P.hospitalEntity.hospitalName = :hName")
    List<DoctorEntity> findDoctorByHospitalName(@Param("hName") String hName);

    @Query("SELECT P FROM DoctorEntity P WHERE P.hospitalEntity.hospitalName = :hName AND P.specialization = :specialization")
    List<DoctorEntity> findDoctorByHospitalNameAndSpecialization(@Param("hName") String hName,@Param("specialization") Specialization specialization);
    
    Optional<DoctorEntity> findBydoctorIdAndHospitalEntity_HospitalId(@Param("doctorId")Long doctorId, @Param("hospitalId")Long hospitalId);
}
