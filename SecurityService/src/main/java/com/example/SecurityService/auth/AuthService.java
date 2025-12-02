package com.example.SecurityService.auth;

import com.example.SecurityService.dto.TokenResponseDto;
import com.example.SecurityService.dto.UserLoginDto;
import com.example.SecurityService.jwtUtilPackage.CustomUserDetailsService;
import com.example.SecurityService.jwtUtilPackage.JwtAuthFilter;
import com.example.SecurityService.jwtUtilPackage.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;

    public TokenResponseDto login(UserLoginDto userLoginDto){

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(userLoginDto.getUsername());
        return new TokenResponseDto(jwtUtil.generateToken(userDetails), jwtUtil.generateRefreshToken(userDetails));

    }
}
