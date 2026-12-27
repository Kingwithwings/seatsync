package com.seatsync.booking.controller;

import com.seatsync.booking.service.ShowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seatsync.booking.dto.MovieRequestDTO;
import com.seatsync.booking.dto.MovieResponseDTO;
import com.seatsync.booking.dto.ShowResponseDTO;
import com.seatsync.booking.service.MovieService;

import jakarta.validation.Valid;

import java.util.List;




@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final ShowService showService;
    private final MovieService movieService;

    public MovieController(MovieService movieService, ShowService showService) {
        this.movieService = movieService;
        this.showService = showService;
    }

    @PostMapping
    public ResponseEntity<MovieResponseDTO> createMovie(
            @Valid @RequestBody MovieRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movieService.createMovie(request));
    }

    @GetMapping
    public ResponseEntity<List<MovieResponseDTO>> getAllMovies() {

        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> getMovieById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @GetMapping("/{movieId}/shows")
    public ResponseEntity<List<ShowResponseDTO>> getShowsByMovieId(Long movieId) {
        return ResponseEntity.ok(showService.getShowsByMovieId(movieId));
    }
    
}