package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.ShowSeat;

public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
    
}
