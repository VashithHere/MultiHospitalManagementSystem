package com.SpringBoot.HospitalManagement.repository;

import com.SpringBoot.HospitalManagement.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRespository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findUserByUserName(String username);
}
