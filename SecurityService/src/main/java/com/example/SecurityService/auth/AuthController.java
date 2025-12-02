package com.example.SecurityService.auth;

import com.example.SecurityService.dto.TokenResponseDto;
import com.example.SecurityService.dto.UserLoginDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.el.parser.Token;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDto> userLogin(@RequestBody UserLoginDto userLoginDto){
     log.info("Hit the controller!!");
        return new ResponseEntity<>(authService.login(userLoginDto), HttpStatus.OK);
    }



}
