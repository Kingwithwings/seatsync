package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seatsync.booking.entity.Movie;
import java.util.Optional;

public interface MovieRepository 
        extends JpaRepository<Movie, Long> {

      
}