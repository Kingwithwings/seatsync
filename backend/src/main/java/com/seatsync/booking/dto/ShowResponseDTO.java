package com.seatsync.booking.dto;

import java.time.LocalDateTime;

public class ShowResponseDTO {
    
    private Long id;
private Long movieId;
private String movieTitle;
private Long screenId;
private String screenName;
private LocalDateTime startTime;
private LocalDateTime endTime;

public ShowResponseDTO(){
    
}

public ShowResponseDTO(Long id, Long movieId, String movieTitle, Long screenId, String screenName,
        LocalDateTime startTime, LocalDateTime endTime) {
    this.id = id;
    this.movieId = movieId;
    this.movieTitle = movieTitle;
    this.screenId = screenId;
    this.screenName = screenName;
    this.startTime = startTime;
    this.endTime = endTime;
}
public Long getId() {
    return id;
}
public void setId(Long id) {
    this.id = id;
}
public Long getMovieId() {
    return movieId;
}
public void setMovieId(Long movieId) {
    this.movieId = movieId;
}
public String getMovieTitle() {
    return movieTitle;
}
public void setMovieTitle(String movieTitle) {
    this.movieTitle = movieTitle;
}
public Long getScreenId() {
    return screenId;
}
public void setScreenId(Long screenId) {
    this.screenId = screenId;
}
public String getScreenName() {
    return screenName;
}
public void setScreenName(String screenName) {
    this.screenName = screenName;
}
public LocalDateTime getStartTime() {
    return startTime;
}
public void setStartTime(LocalDateTime startTime) {
    this.startTime = startTime;
}
public LocalDateTime getEndTime() {
    return endTime;
}
public void setEndTime(LocalDateTime endTime) {
    this.endTime = endTime;
}



}
