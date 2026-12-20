package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Show;

public interface ShowRepository extends JpaRepository<Show,Long> {
    
}
