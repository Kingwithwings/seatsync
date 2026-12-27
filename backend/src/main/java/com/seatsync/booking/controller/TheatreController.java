package com.seatsync.booking.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seatsync.booking.dto.ScreenResponseDTO;
import com.seatsync.booking.dto.TheatreRequestDTO;

import com.seatsync.booking.dto.TheatreResponseDTO;
import com.seatsync.booking.service.ScreenService;
import com.seatsync.booking.service.TheatreService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api/theatres")
public class TheatreController {

    private final TheatreService theatreService;
    private final ScreenService screenService;

    public TheatreController(TheatreService theatreService,ScreenService screenService){
        this.theatreService = theatreService;
        this.screenService = screenService;
    }
    
     @PostMapping
    public ResponseEntity<TheatreResponseDTO> createTheatre(
            @Valid @RequestBody TheatreRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(theatreService.createTheatre(request));
    }

    @GetMapping
    public ResponseEntity<List<TheatreResponseDTO>> getAllTheatres() {

        return ResponseEntity.ok(theatreService.getAllTheatres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TheatreResponseDTO> getTheatreById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(theatreService.getTheatreById(id));
    }

    @GetMapping("{theatreId}/screens")
    public ResponseEntity<List<ScreenResponseDTO>> getScreensByTheatreId(@PathVariable Long theatreId) {
        return ResponseEntity.ok(screenService.getScreensByTheatreId(theatreId));
    }
    
}
    

