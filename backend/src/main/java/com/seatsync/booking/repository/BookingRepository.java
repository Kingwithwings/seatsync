package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking,Long>{
    
}
