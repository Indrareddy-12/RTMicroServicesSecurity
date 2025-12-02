package com.example.ProductService.security;

import org.springframework.stereotype.Component;

@Component
public class ExtractToken {

    private static  final ThreadLocal<String> thread=new ThreadLocal<>();

    public static String getToken(){

        return thread.get();

    }
    public static void setToken(String token){

        thread.set(token);
    }


}