package com.seatsync.booking.dto;

import com.seatsync.booking.enums.SeatType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SeatRequestDTO {
    @NotBlank
private String seatNumber;

@NotNull
private SeatType seatType;

@NotNull
private Long screenId;

public SeatRequestDTO(){

}

public SeatRequestDTO(String seatNumber, SeatType seatType,  Long screenId) {
    this.seatNumber = seatNumber;
    this.seatType = seatType;
    this.screenId = screenId;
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
