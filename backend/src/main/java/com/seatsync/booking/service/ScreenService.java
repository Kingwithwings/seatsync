package com.seatsync.booking.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.seatsync.booking.dto.ScreenRequestDTO;
import com.seatsync.booking.dto.ScreenResponseDTO;
import com.seatsync.booking.entity.Screen;
import com.seatsync.booking.entity.Theatre;
import com.seatsync.booking.repository.ScreenRepository;
import com.seatsync.booking.repository.TheatreRepository;

import java.util.List;

@Service
public class ScreenService{

    private final TheatreRepository theatreRepository;
    private final ScreenRepository screenRepository;

    public ScreenService(TheatreRepository theatreRepository,ScreenRepository screenRepository){
        this.theatreRepository = theatreRepository;
        this.screenRepository = screenRepository;
    }

    public ScreenResponseDTO createScreen(ScreenRequestDTO request){

        Theatre theatre = theatreRepository.findById(request.getTheatreId())
        .orElseThrow(() -> new ResponseStatusException(  HttpStatus.NOT_FOUND,
            "Theatre not found"
        ));
        Screen screen = new Screen();
        screen.setName(request.getName());
        screen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(screen);

        return mapToDto(savedScreen);
    }

    public ScreenResponseDTO getScreenById(Long id){
        Screen screen = screenRepository.findById(id).orElseThrow(() -> new ResponseStatusException(  HttpStatus.NOT_FOUND,
            "Screen not found"
        ));
        return mapToDto(screen);
    }

    public List<ScreenResponseDTO> getScreensByTheatreId(
        Long theatreId) {

    if (!theatreRepository.existsById(theatreId)) {
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Theatre not found"
        );
    }

    return screenRepository.findByTheatre_Id(theatreId)
        .stream()
        .map(this::mapToDto)
        .toList();
}

    private ScreenResponseDTO mapToDto(Screen request){
        ScreenResponseDTO response = new ScreenResponseDTO();
        response.setId(request.getId());
        response.setName(request.getName());
        response.setTheatreId(request.getTheatre().getId());

        return response;

        
    }
}