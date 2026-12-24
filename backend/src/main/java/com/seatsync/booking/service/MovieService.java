package com.seatsync.booking.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.seatsync.booking.dto.MovieRequestDTO;
import com.seatsync.booking.dto.MovieResponseDTO;
import com.seatsync.booking.entity.Movie;
import com.seatsync.booking.repository.MovieRepository;
import java.util.Optional;
import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository= movieRepository;

    }
    
    public MovieResponseDTO createMovie(MovieRequestDTO request){

        Movie newMovie = new Movie();
        newMovie.setTitle(request.getTitle());
        newMovie.setDescription(request.getDescription());
        newMovie.setDurationMinutes(request.getDurationMinutes());
        newMovie.setGenre(request.getGenre());
        newMovie.setLanguage(request.getLanguage());
        newMovie.setReleaseDate(request.getReleaseDate());
        
      Movie savedMovie =  movieRepository.save(newMovie);
       
        return mapToDTO(savedMovie);
    }

    public List<MovieResponseDTO> getAllMovies(){
       return  movieRepository.findAll()
    .stream()
    .map(this::mapToDTO)
    .toList();

    }

   public MovieResponseDTO getMovieById(Long id) {

    Movie movie = movieRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Movie not found"
        ));

    return mapToDTO(movie);
}
    private MovieResponseDTO mapToDTO(Movie savedMovie){
        
      MovieResponseDTO response = new MovieResponseDTO();
        response.setTitle(savedMovie.getTitle());
        response.setDescription(savedMovie.getDescription());
        response.setDurationMinutes(savedMovie.getDurationMinutes());
        response.setGenre(savedMovie.getGenre());
        response.setLanguage(savedMovie.getLanguage());
        response.setReleaseDate(savedMovie.getReleaseDate());
        response.setId(savedMovie.getId());
        return response;

    }
}
