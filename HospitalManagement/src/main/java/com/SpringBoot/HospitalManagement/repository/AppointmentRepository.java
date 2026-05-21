package com.SpringBoot.HospitalManagement.repository;

import com.SpringBoot.HospitalManagement.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {

    @Query("SELECT P FROM AppointmentEntity P WHERE P.patientEntity.patientId = :id")
    List<AppointmentEntity> findAllAppointmentsByPatientId(@Param("id") Long id);

    @Query("SELECT P FROM AppointmentEntity P WHERE P.patientEntity.patientId = :patientId AND P.appointmentId = :appointmentId")
    Optional<AppointmentEntity> findByAppointmentId(@Param("patientId") Long patientId,@Param("appointmentId") Long appointmentId);

    List<AppointmentEntity> findByDoctorEntity_DoctorIdAndHospitalEntity_HospitalIdAndLocalDate(Long doctorId, Long hospitalId, LocalDate date);

    boolean existsByDoctorEntity_DoctorIdAndHospitalEntity_HospitalIdAndLocalDateAndStartTime(Long doctorId, Long hospitalId, LocalDate date, LocalTime startTime);
}
