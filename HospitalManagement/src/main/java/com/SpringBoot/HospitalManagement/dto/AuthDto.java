package com.SpringBoot.HospitalManagement.dto;

import lombok.*;

@Builder
@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class AuthDto {
    private String token;
    private Long id;
    private String name;
    private  int age;
    private String phoneNo;
    private String email;
    private Long AppointmentsBooked;

}
