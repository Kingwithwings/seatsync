package com.seatsync.booking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

public class ShowRequestDTO {
    
    @NotNull
private Long movieId;

@NotNull
private Long screenId;

@NotNull
@Future
private LocalDateTime startTime;

@NotNull
@DecimalMin("0.01")
private BigDecimal basePrice;


public ShowRequestDTO() {
    
}

public ShowRequestDTO(@NotNull Long movieId, @NotNull Long screenId, @NotNull @Future LocalDateTime startTime,
        @NotNull @DecimalMin("0.01") BigDecimal basePrice) {
    this.movieId = movieId;
    this.screenId = screenId;
    this.startTime = startTime;
    this.basePrice = basePrice;
}

public Long getMovieId() {
    return movieId;
}

public void setMovieId(Long movieId) {
    this.movieId = movieId;
}

public Long getScreenId() {
    return screenId;
}

public void setScreenId(Long screenId) {
    this.screenId = screenId;
}

public LocalDateTime getStartTime() {
    return startTime;
}

public void setStartTime(LocalDateTime startTime) {
    this.startTime = startTime;
}

public BigDecimal getBasePrice() {
    return basePrice;
}

public void setBasePrice(BigDecimal basePrice) {
    this.basePrice = basePrice;
}


}
