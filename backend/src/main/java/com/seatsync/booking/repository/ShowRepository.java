package com.seatsync.booking.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seatsync.booking.entity.Show;

import java.util.List;



public interface ShowRepository extends JpaRepository<Show,Long> {
    boolean existsByScreen_IdAndStartTimeLessThanAndEndTimeGreaterThan(
    Long screenId,
    LocalDateTime newEnd,
    LocalDateTime newStart
);

List<Show> findAllByMovieId(Long id);


}
