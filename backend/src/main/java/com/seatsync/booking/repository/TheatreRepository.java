package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Theatre;

public interface TheatreRepository extends JpaRepository<Theatre,Long> {
    
}
