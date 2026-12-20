package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.BookingItem;


public interface BookingItemRepository 
        extends JpaRepository<BookingItem, Long> {
}