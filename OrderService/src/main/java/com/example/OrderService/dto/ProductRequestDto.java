package com.example.OrderService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ProductRequestDto {

    private String name;
    private int quantity;
}
