package com.seatsync.booking.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
    
}
