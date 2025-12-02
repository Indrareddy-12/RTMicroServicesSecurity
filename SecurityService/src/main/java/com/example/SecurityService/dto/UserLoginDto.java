package com.example.SecurityService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UserLoginDto {

    private String username;
    private String password;
}
