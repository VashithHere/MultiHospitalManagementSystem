package com.SpringBoot.HospitalManagement.service.serviceImpl;

import com.SpringBoot.HospitalManagement.entity.UserEntity;
import com.SpringBoot.HospitalManagement.repository.UserRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRespository userRespository;

    @Override
    public UserDetails loadUserByUsername(String username)  {
        UserEntity userEntity = userRespository.findUserByUserName(username)
                .orElseThrow(()->new UsernameNotFoundException("User Not Found With UserName: "+username));
        System.out.println("Fetching user from DB: " + username);

        return User
                .builder()
                .username(userEntity.getUserName())
                .password(userEntity.getPassword())
                .roles(userEntity.getRole().name())
                .build();
    }
}
