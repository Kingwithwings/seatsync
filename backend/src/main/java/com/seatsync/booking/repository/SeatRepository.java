package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat,Long> {
    
}
