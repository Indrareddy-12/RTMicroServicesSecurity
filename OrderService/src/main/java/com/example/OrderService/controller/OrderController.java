package com.example.OrderService.controller;

import com.example.OrderService.Service.OrderService;
import com.example.OrderService.dto.Product;
import com.example.OrderService.dto.ProductRequestDto;
import com.example.OrderService.dto.ProductResponseDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/order")
@Slf4j public class OrderController {

    private final OrderService orderService;

   @GetMapping("/byId/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
       log.info("Request Hit the Order Controller !!");
     return new ResponseEntity<>(orderService.getProductById(id), HttpStatus.OK);
    }


     @GetMapping("/all")
    public ResponseEntity<List<Product>> getAllProducts(){

      log.info("Request Hit the Order Controller !!");
       return new ResponseEntity<>(orderService.getAllProducts(),HttpStatus.OK);

    }
    @PostMapping("/orderProduct")
    public ProductResponseDto orderProduct(@RequestBody ProductRequestDto productRequestDto){

        log.info("Request Hit the Order Controller !!");

        return orderService.orderProduct(productRequestDto).getBody();

    }
}
