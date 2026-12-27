package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Seat;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat,Long> {
    List<Seat> findByScreen_Id(Long screenId);

boolean existsByScreen_IdAndSeatNumber(
    Long screenId,
    String seatNumber
);
}
