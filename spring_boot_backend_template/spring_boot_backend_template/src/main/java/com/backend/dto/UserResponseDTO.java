package com.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {

    private Long id;

    private String name;

    private String email;

    private String mobileNo;

    private double balance;

    private String role;
    
    private String panNo;

}