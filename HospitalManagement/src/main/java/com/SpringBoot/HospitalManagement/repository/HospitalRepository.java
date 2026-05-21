package com.SpringBoot.HospitalManagement.repository;

import com.SpringBoot.HospitalManagement.entity.HospitalEntity;
import com.SpringBoot.HospitalManagement.entity.enums.City;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HospitalRepository extends JpaRepository<HospitalEntity, Long> {
    List<HospitalEntity> findByLocation(City city);
}
