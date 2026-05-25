package com.example.spring_security_application.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String greet(HttpServletRequest request)
    {

        return "Hello Learning Spring Security Session ID: " + request.getSession().getId();
    }
}
