package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Screen;

public interface ScreenRepository extends JpaRepository<Screen,Long> {
    
}
