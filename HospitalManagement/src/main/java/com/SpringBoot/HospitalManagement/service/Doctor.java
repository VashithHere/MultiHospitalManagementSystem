package com.SpringBoot.HospitalManagement.service;

import com.SpringBoot.HospitalManagement.dto.DoctorDto;
import com.SpringBoot.HospitalManagement.entity.enums.Specialization;
import org.w3c.dom.ls.LSProgressEvent;

import javax.print.Doc;
import java.util.List;

public interface Doctor {
//    List<DoctorDto> findBySpecialization(Specialization specialization);

    List<DoctorDto> findDoctorByHospitalId(Long id);

    List<DoctorDto> findDoctorByHospitalAndSpecialization(Long id, Specialization specialization);

    List<DoctorDto> findDoctorByHospitalName(String hName);

    List<DoctorDto> findDoctorByHospitalNameAndSpecialization(String hName, Specialization specialization);
}
