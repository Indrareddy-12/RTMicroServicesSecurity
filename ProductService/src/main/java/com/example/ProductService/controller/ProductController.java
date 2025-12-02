package com.example.ProductService.controller;

import com.example.ProductService.dto.ProductRequestDto;
import com.example.ProductService.dto.ProductResponseDto;
import com.example.ProductService.model.Product;
import com.example.ProductService.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProducts(){

        log.info("Hit the Product Controller");
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);

    }

    @PostMapping("/order")
    public ResponseEntity<ProductResponseDto> orderProduct(@RequestBody ProductRequestDto productRequestDto){
        log.info("Hit the Product Controller");

        return new ResponseEntity<>(productService.orderProduct(productRequestDto),HttpStatus.OK);

    }
    @GetMapping("/byId/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        log.info("Hit the Product Controller");

        return new ResponseEntity<>(productService.getProductById(id),HttpStatus.OK);
    }
}
