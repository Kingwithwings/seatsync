package com.seatsync.booking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.seatsync.booking.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByScreen_Id(Long screenId);

    boolean existsByScreen_IdAndSeatNumber(
        Long screenId,
        String seatNumber
    );
}