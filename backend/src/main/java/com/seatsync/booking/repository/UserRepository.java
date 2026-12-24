package com.seatsync.booking.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.User;
import java.util.List;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User>  findByEmail(String email);

    boolean existsByEmail(String email);
    
}
