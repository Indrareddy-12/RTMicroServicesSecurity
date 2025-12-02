package com.example.OrderService.security;

import jakarta.servlet.Servlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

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
