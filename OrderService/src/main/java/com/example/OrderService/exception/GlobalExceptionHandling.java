package com.example.OrderService.exception;

import com.example.OrderService.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandling {


    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleProductNotFoundException(ProductNotFoundException ex){


        Map<String,Object> map=new HashMap<>();

        map.put("Error","Product Not Found");
        map.put("message",ex.getMessage());
        map.put("TimeStamp",System.currentTimeMillis());
        map.put("status code","404");

        return new ResponseEntity<>(map, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(InsufficientQuantityException.class)
    public ResponseEntity<ErrorResponseDto> handleInsufficientException(InsufficientQuantityException ex){


        return new ResponseEntity<>(new ErrorResponseDto("INSUFFICIENT_STOCK",ex.getMessage().substring(104),409),HttpStatus.CONFLICT);
    }

}
