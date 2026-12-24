package com.seatsync.booking.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import com.seatsync.booking.dto.TheatreRequestDTO;
import com.seatsync.booking.dto.TheatreResponseDTO;

import com.seatsync.booking.entity.Theatre;
import com.seatsync.booking.repository.TheatreRepository;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository){
        this.theatreRepository = theatreRepository;
    }

    public TheatreResponseDTO createTheatre(TheatreRequestDTO request){
        Theatre theatre = new Theatre();
        theatre.setAddress(request.getAddress());
        theatre.setCity(request.getCity());
        theatre.setName(request.getName());

        Theatre savedtheatre = theatreRepository.save(theatre);
        return mapToDTO(savedtheatre);
    }

    public List<TheatreResponseDTO> getAllTheatres(){
        return theatreRepository.findAll()
        .stream()
        .map(this::mapToDTO)
        .toList();
    }

    public TheatreResponseDTO getTheatreById(Long id){
        Theatre theatre = theatreRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Theatre not found"
        ));

        return mapToDTO(theatre);
    }

     private TheatreResponseDTO mapToDTO(Theatre savedTheatre){
        
      TheatreResponseDTO response = new TheatreResponseDTO();
      response.setId(savedTheatre.getId());
      response.setAddress(savedTheatre.getAddress());
      response.setCity(savedTheatre.getCity());
      response.setName(savedTheatre.getName());
       
        return response;

    }


    
}
