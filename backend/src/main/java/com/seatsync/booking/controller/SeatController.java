package com.seatsync.booking.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seatsync.booking.dto.SeatResponseDTO;
import com.seatsync.booking.dto.SeatRequestDTO;
import com.seatsync.booking.service.SeatService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/seats")
public class SeatController {
    
    private final SeatService seatService;

    public SeatController(SeatService seatService){
        this.seatService = seatService;
    }
    @PostMapping
    public ResponseEntity<SeatResponseDTO> createSeat(@Valid@RequestBody SeatRequestDTO request) {
        
        
        return ResponseEntity.status(HttpStatus.CREATED).body(seatService.createSeat(request));
    }

    @GetMapping("/{id}")
   public ResponseEntity<SeatResponseDTO> getSeatById(@PathVariable Long id) {
        
        
        return ResponseEntity.ok(seatService.getSeatById(id));
    }
    
    
}
