package com.github.anoop92.pulsewatch.auth.controller;

import com.github.anoop92.pulsewatch.auth.dto.RegisterRequest;
import com.github.anoop92.pulsewatch.auth.dto.RegisterResponse;
import com.github.anoop92.pulsewatch.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Register {
    AuthService authService;
    @Autowired
    public Register(AuthService authService){
        this.authService = authService;
    }
    @GetMapping("/v1/auth/register")
    public String get(){
        return "Welcome to register page.....";
    }
    @PostMapping("/v1/auth/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request){
        return  authService.register(request);
    }

}
