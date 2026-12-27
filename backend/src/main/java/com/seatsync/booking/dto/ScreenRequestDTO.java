package com.seatsync.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ScreenRequestDTO {
    @NotBlank
private String name;

@NotNull
private Long theatreId;

public ScreenRequestDTO(){
    
}

public void setTheatreId(Long theatreId) {
    this.theatreId = theatreId;
}


public ScreenRequestDTO(String name, Long theatreId) {
    this.name = name;
    this.theatreId = theatreId;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public Long getTheatreId() {
    return theatreId;
}


}
