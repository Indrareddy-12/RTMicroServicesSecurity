package com.example.OrderService.configuration;

import com.example.OrderService.security.CustomInterceptor;
import lombok.AllArgsConstructor;
import org.apache.http.impl.client.HttpClients;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

@Configuration
@AllArgsConstructor
public class config {


    private final CustomInterceptor customInterceptor;
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {

        RestTemplate restTemplate = new RestTemplate();

        SimpleClientHttpRequestFactory httpRequestFactory = new SimpleClientHttpRequestFactory();
        httpRequestFactory.setConnectTimeout(9000);
        httpRequestFactory.setReadTimeout(9000);
        restTemplate.setRequestFactory(httpRequestFactory);
        restTemplate.getInterceptors().add(customInterceptor);
        return restTemplate;
    }
}
