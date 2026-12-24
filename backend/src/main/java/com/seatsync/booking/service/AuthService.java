package com.seatsync.booking.service;

import java.util.Locale;

import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.seatsync.booking.dto.LoginRequestDTO;
import com.seatsync.booking.dto.LoginResponseDTO;
import com.seatsync.booking.dto.RegisterRequestDTO;
import com.seatsync.booking.dto.RegisterResponseDTO;
import com.seatsync.booking.repository.UserRepository;
import com.seatsync.booking.security.JwtUtils;
import com.seatsync.booking.entity.User;
import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    
    private final PasswordEncoder passwordEncoder;

    private final JwtUtils jwtUtil;

    public AuthService(UserRepository userRepository , PasswordEncoder passwordEncoder , JwtUtils jwtUtil){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public RegisterResponseDTO register(RegisterRequestDTO request){
        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);

       if(!userRepository.existsByEmail(email)){
         String encodedPassword =  passwordEncoder.encode(request.getPassword());
         User user = new User();
         user.setName(request.getName());
         user.setEmail(email);
         user.setPassword(encodedPassword);
        User savedUser = userRepository.save(user); 

         RegisterResponseDTO result = new RegisterResponseDTO();
         result.setId(savedUser.getId());
         result.setName(savedUser.getName());
         result.setEmail(savedUser.getEmail());
         result.setMessage("user registered successfully");

         return result;
       } 
       throw new ResponseStatusException(
    HttpStatus.CONFLICT,
    "Email already registered"
);
    }

    public LoginResponseDTO login(LoginRequestDTO request){

        String email = request.getEmail().trim().toLowerCase(Locale.ROOT);
        User user = userRepository.findByEmail(email)
    .orElseThrow(() -> new ResponseStatusException(
        HttpStatus.UNAUTHORIZED,
        "Invalid email or password"
    ));

    if(passwordEncoder.matches(request.getPassword(), user.getPassword())){
      String token = jwtUtil.generateToken(email);
      LoginResponseDTO response = new LoginResponseDTO();
      response.setEmail(email);
      response.setRole(user.getRole());
      response.setTokenType("Bearer");
      response.setToken(token);
      return response; 
      
    }
    throw new ResponseStatusException(
    HttpStatus.UNAUTHORIZED,
    "Invalid email or password"
);
   
        
    }
}
