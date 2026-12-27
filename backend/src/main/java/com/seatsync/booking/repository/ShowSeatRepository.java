package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.ShowSeat;

import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
    
    List<ShowSeat> findAllByShowId(Long id);
}
