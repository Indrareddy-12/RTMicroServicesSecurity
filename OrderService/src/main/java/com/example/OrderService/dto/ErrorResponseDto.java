package com.example.OrderService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ErrorResponseDto {

    private String error;
    private String message;
    private int code;
}
