package com.example.ProductService.service;

import com.example.ProductService.dto.ProductRequestDto;
import com.example.ProductService.dto.ProductResponseDto;
import com.example.ProductService.exception.ProductNotFoundException;
import com.example.ProductService.exception.InsufficientQuantityException;
import com.example.ProductService.model.Product;
import com.example.ProductService.repository.ProdRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class ProductService {

    private  final ProdRepository prodRepository;

    public List<Product> getAllProducts(){

        return prodRepository.findAll();

    }

    public ProductResponseDto orderProduct(ProductRequestDto productRequestDto){

        String name= productRequestDto.getName();

        Product product=prodRepository.findByName(name).orElseThrow(()->new
                ProductNotFoundException("Product Not Found with the name: "+name));

        int requestedQuantity=productRequestDto.getQuantity();

        int availableQuantity=product.getAvailableQuantity();


        if(requestedQuantity>availableQuantity){

          throw new  InsufficientQuantityException("Out Of Stock !! AvailableQuantity: "+availableQuantity);
        }

        prodRepository.save(product);

        double totalAmount=product.getPrice()* productRequestDto.getQuantity();


     return new ProductResponseDto(product.getName(),totalAmount,"SUCCESS");


    }


    public Product getProductById(int id){

        return prodRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product Not Found with id :"+id));

    }


}
