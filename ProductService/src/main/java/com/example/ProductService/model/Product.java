package com.example.ProductService.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Flipkart")
@Data
public class Product {

    @Id
    private int id;

    private String name;

    private double price;

    private int availableQuantity;

}
