package com.example.ProductService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ProductResponseDto {

    private String name;

    private double totalAmount;

    private String status;
}
