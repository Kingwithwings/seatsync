 package com.seatsync.booking.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.seatsync.booking.dto.MovieRequestDTO;
import com.seatsync.booking.dto.MovieResponseDTO;
import com.seatsync.booking.dto.ShowResponseDTO;
import com.seatsync.booking.service.MovieService;
import com.seatsync.booking.service.ShowService;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;
    private final ShowService showService;

    public MovieController(MovieService movieService,
                           ShowService showService) {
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
    public ResponseEntity<List<ShowResponseDTO>> getShowsByMovieId(
            @PathVariable("movieId") Long movieId) {

        return ResponseEntity.ok(
                showService.getShowsByMovieId(movieId));
    }
}