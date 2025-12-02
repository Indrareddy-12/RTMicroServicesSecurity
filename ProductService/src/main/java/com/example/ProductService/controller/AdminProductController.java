//package com.example.ProductService.controller;
//
//import com.example.ProductService.model.Product;
//import com.example.ProductService.service.ProductService;
//import lombok.AllArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/admin")
//@AllArgsConstructor
//public class AdminProductController {
//
//    private final ProductService productService;
//
//    @GetMapping("/all")
//    public ResponseEntity<List<Product>> getAll(){
//
//        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
//    }
//
//
//}
