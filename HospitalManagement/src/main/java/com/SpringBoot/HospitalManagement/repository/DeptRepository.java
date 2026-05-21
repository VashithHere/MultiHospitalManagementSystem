package com.SpringBoot.HospitalManagement.repository;

import com.SpringBoot.HospitalManagement.entity.DeptEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeptRepository extends JpaRepository<DeptEntity, Long> {
}
