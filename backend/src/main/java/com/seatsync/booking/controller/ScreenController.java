package com.seatsync.booking.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seatsync.booking.dto.ScreenRequestDTO;
import com.seatsync.booking.dto.ScreenResponseDTO;
import com.seatsync.booking.dto.SeatResponseDTO;
import com.seatsync.booking.service.ScreenService;
import com.seatsync.booking.service.SeatService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;



@RestController
@RequestMapping("/api/screens")
public class ScreenController {

     private final ScreenService screenService;
      private final SeatService seatService;

     public ScreenController(ScreenService screenService,SeatService seatService){
        this.screenService = screenService;
        this.seatService = seatService;
     }

    @PostMapping
    public ResponseEntity<ScreenResponseDTO> createScreen(@Valid@RequestBody ScreenRequestDTO request) {
        
        
        return ResponseEntity.status(HttpStatus.CREATED).body(screenService.createScreen(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScreenResponseDTO> getScreenById(@PathVariable Long id) {
       return ResponseEntity.ok(screenService.getScreenById(id));
    }

    @GetMapping("/{screenId}/seats")
    public ResponseEntity<List<SeatResponseDTO>> getSeatsByScreenId(@PathVariable Long screenId) {
       return ResponseEntity.ok(seatService.getSeatsByScreenId(screenId));
    }

    


    
    
    
}
