package com.seatsync.booking.dto;

import com.seatsync.booking.enums.SeatType;

public class SeatResponseDTO {
    private Long id;
private String seatNumber;
private SeatType seatType;
private Long screenId;
public Long getId() {
    return id;
}
public SeatResponseDTO(){

}
public SeatResponseDTO(Long id, String seatNumber, SeatType seatType, Long screenId) {
    this.id = id;
    this.seatNumber = seatNumber;
    this.seatType = seatType;
    this.screenId = screenId;
}
public void setId(Long id) {
    this.id = id;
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
public Long getScreenId() {
    return screenId;
}
public void setScreenId(Long screenId) {
    this.screenId = screenId;
}

}
