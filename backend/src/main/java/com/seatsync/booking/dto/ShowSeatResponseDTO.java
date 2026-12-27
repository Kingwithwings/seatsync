package com.seatsync.booking.dto;

import java.math.BigDecimal;

import com.seatsync.booking.enums.SeatStatus;
import com.seatsync.booking.enums.SeatType;

public class ShowSeatResponseDTO {
    

    private Long id;
private Long seatId;
private String seatNumber;
private SeatType seatType;
private SeatStatus status;
private BigDecimal price;



public ShowSeatResponseDTO(){
    
}

public ShowSeatResponseDTO(Long id, Long seatId, String seatNumber, SeatType seatType, SeatStatus status,
        BigDecimal price) {
    this.id = id;
    this.seatId = seatId;
    this.seatNumber = seatNumber;
    this.seatType = seatType;
    this.status = status;
    this.price = price;
}
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public Long getSeatId() {
    return seatId;
}
public void setSeatId(Long seatId) {
    this.seatId = seatId;
}
public String getSeatNumber() {
    return seatNumber;
}
public void setSeatNumber(String seatNumber) {
    this.seatNumber = seatNumber;
}
public SeatType getSeatType() {
    return seatType;
}
public void setSeatType(SeatType seatType) {
    this.seatType = seatType;
}
public SeatStatus getStatus() {
    return status;
}
public void setStatus(SeatStatus status) {
    this.status = status;
}
public BigDecimal getPrice() {
    return price;
}
public void setPrice(BigDecimal price) {
    this.price = price;
}


}
