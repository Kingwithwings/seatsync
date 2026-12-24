package com.seatsync.booking.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.*;


public class MovieResponseDTO {

    @NotNull
     private Long id;
     @NotBlank
    private String title;

    private String description;

   
    @NotNull@Positive
    private int durationMinutes; // in minutes
     
   @NotBlank
    private String genre;

   @NotBlank
    private String language;

    @NotNull
    private LocalDate releaseDate; // Consider using LocalDate for better date handling

    public MovieResponseDTO() {
    }

    public MovieResponseDTO(Long id,String title, String description,  int duration, String genre, String language, LocalDate releaseDate) {
        this.id = id;
        this.title = title;
        this.description = description;
       
        this.durationMinutes = duration;
        this.genre = genre;
        this.language = language;
        this.releaseDate = releaseDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

   
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
}
