package com.SpringBoot.HospitalManagement.service.serviceImpl;

import com.SpringBoot.HospitalManagement.dto.AuthDto;
import com.SpringBoot.HospitalManagement.dto.LogInDto;
import com.SpringBoot.HospitalManagement.dto.PatientDto;
import com.SpringBoot.HospitalManagement.dto.PatientSignUpDto;
import com.SpringBoot.HospitalManagement.entity.PatientEntity;
import com.SpringBoot.HospitalManagement.entity.UserEntity;
import com.SpringBoot.HospitalManagement.entity.enums.Role;
import com.SpringBoot.HospitalManagement.repository.PatientRespository;
import com.SpringBoot.HospitalManagement.repository.UserRespository;
import com.SpringBoot.HospitalManagement.service.Auth;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.firewall.RequestRejectedException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService implements Auth {

    private final UserRespository userRespository;
    private final PatientRespository patientRespository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private  final AuthenticationManager authenticationManager;
//    private final JWTService jwtService;

//    ************************STATEFUL SERVICE****************************
    @Transactional
    @Override
    public PatientDto patientSignUp(PatientSignUpDto signUpDto, HttpServletRequest request) {
        UserEntity userEntity = UserEntity
                .builder()
                .userName(signUpDto.getUserName())
                .password(passwordEncoder.encode(signUpDto.getPassword()))
                .role(Role.PATIENT)
                .build();

        PatientEntity patientEntity = PatientEntity
                .builder()
                .patientName(signUpDto.getName())
                .patientPhoneNo(signUpDto.getPhoneNo())
                .patientAge(signUpDto.getAge())
                .patientEmail(signUpDto.getUserName())
                .city(signUpDto.getCity())
                .build();

        UserEntity userEntity1 = userRespository.save(userEntity);
        patientEntity.setUserEntity(userEntity);
        PatientEntity patientEntity1 = patientRespository.save(patientEntity);
        logInCheck(signUpDto.getUserName(),signUpDto.getPassword());

        return modelMapper.map(patientEntity1,PatientDto.class);
    }

    public String logInCheck(String userName, String password){
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userName,password));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        return "Logged In Successfully";
    }

    @Override
    public String logIn(LogInDto logInDto, HttpServletRequest request) {
        return logInCheck(logInDto.getUserName(),logInDto.getPassword());
    }


}
