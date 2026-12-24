package com.seatsync.booking.controller;

import org.springframework.web.bind.annotation.RestController;

import com.seatsync.booking.dto.LoginRequestDTO;
import com.seatsync.booking.dto.LoginResponseDTO;
import com.seatsync.booking.dto.RegisterRequestDTO;
import com.seatsync.booking.dto.RegisterResponseDTO;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.security.core.Authentication;

import com.seatsync.booking.service.AuthService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }
    
    @PostMapping("register")
    public ResponseEntity<RegisterResponseDTO> registerUser(@Valid @RequestBody RegisterRequestDTO request) {
        
     return ResponseEntity.status(HttpStatus.CREATED)
    .body(authService.register(request));
        
        
    }
    
    @PostMapping("login")
    public ResponseEntity<LoginResponseDTO> loginUser(@Valid @RequestBody LoginRequestDTO request){
        return ResponseEntity.status(HttpStatus.OK)
    .body(authService.login(request));
    }

    @GetMapping("/me")
public ResponseEntity<String> getCurrentUser(
        Authentication authentication) {

    return ResponseEntity.ok(authentication.getName());
}
      
}
