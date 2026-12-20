package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seatsync.booking.entity.Movie;

public interface MovieRepository 
        extends JpaRepository<Movie, Long> {
}