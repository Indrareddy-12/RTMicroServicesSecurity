package com.example.OrderService.Service;

import com.example.OrderService.dto.Product;
import com.example.OrderService.dto.ProductRequestDto;
import com.example.OrderService.dto.ProductResponseDto;
import com.example.OrderService.exception.InsufficientQuantityException;
import com.example.OrderService.exception.ProductNotFoundException;
import com.example.OrderService.security.ExtractToken;
import lombok.AllArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;


@Service
public class OrderService {

    private final RestTemplate restTemplate;
    public String url="lb://PRODUCTSERVICE/product";

    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Product> getAllProducts(){

//        HttpHeaders headers=new HttpHeaders();
//        headers.add("Authorization",ExtractToken.getToken());
//        HttpEntity<HttpHeaders>http=new HttpEntity<>(headers);
        System.out.println(ExtractToken.getToken());
     List<Product> products= restTemplate
             .exchange(url+"/all", HttpMethod.GET,null, new ParameterizedTypeReference<List<Product>>() {
     }).getBody();
        return products;
    }


    public Product getProductById(int id){

    Product product=restTemplate.getForObject(url+"/byId/"+id, Product.class);

    return product;

    }


    public ResponseEntity<ProductResponseDto> orderProduct(ProductRequestDto productRequestDto){
  try {
      HttpHeaders headers = new HttpHeaders();

      HttpEntity<ProductRequestDto> productResponseDtoHttpEntity = new HttpEntity<>(productRequestDto, headers);

      ResponseEntity<ProductResponseDto> exchange = restTemplate.exchange(url + "/order", HttpMethod.POST, productResponseDtoHttpEntity, ProductResponseDto.class);
      return exchange;

  } catch (HttpClientErrorException.Conflict ex) {
      throw new InsufficientQuantityException(ex.getMessage());
  }
  catch (HttpClientErrorException.NotFound ex){
      throw new ProductNotFoundException(ex.getMessage());
  }

    }
}
