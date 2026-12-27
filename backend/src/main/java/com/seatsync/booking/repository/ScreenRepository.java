package com.seatsync.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.seatsync.booking.entity.Screen;


import jakarta.persistence.LockModeType;

import java.util.List;
import java.util.Optional;


public interface ScreenRepository extends JpaRepository<Screen,Long> {
    
   List<Screen> findByTheatre_Id(Long theatreId);

   @Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT s FROM Screen s WHERE s.id = :id")
Optional<Screen> findByIdForUpdate(@Param("id") Long id);
}
