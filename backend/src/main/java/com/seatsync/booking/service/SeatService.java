package com.seatsync.booking.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.seatsync.booking.dto.SeatRequestDTO;
import com.seatsync.booking.dto.SeatResponseDTO;
import com.seatsync.booking.entity.Screen;
import com.seatsync.booking.entity.Seat;
import com.seatsync.booking.repository.ScreenRepository;
import com.seatsync.booking.repository.SeatRepository;
import java.util.List;
import java.util.Locale;

@Service
public class SeatService {

    private final ScreenRepository screenRepository;
     private final SeatRepository seatRepository;


    public SeatService(ScreenRepository screenRepository,SeatRepository seatRepository){
        this.screenRepository = screenRepository;
        this.seatRepository = seatRepository;
    }
    
    public SeatResponseDTO createSeat(SeatRequestDTO request){
       
         Screen screen = screenRepository.findById(request.getScreenId()).orElseThrow(() -> new ResponseStatusException(  HttpStatus.NOT_FOUND,
            "Screen not found"
        ));;
        String seatNumber = request.getSeatNumber()
    .trim()
    .toUpperCase(Locale.ROOT);

if (seatRepository.existsByScreen_IdAndSeatNumber(
        request.getScreenId(), seatNumber)) {

    throw new ResponseStatusException(
        HttpStatus.CONFLICT,
        "Seat number already exists in this screen"
    );
}
        Seat seat = new Seat();
        seat.setSeatNumber(request.getSeatNumber());
        seat.setSeatType(request.getSeatType());
        seat.setScreen(screen);

        Seat savedSeat = seatRepository.save(seat);

        return mapToDto(savedSeat);
    }

    public SeatResponseDTO getSeatById(Long id){
      Seat seat =  seatRepository.findById(id).orElseThrow(() -> new ResponseStatusException(  HttpStatus.NOT_FOUND,
            "Seat not found"
        ));
      return mapToDto(seat);
    } 

    public List<SeatResponseDTO> getSeatsByScreenId(Long screenId){
        if(!screenRepository.existsById(screenId)){
             throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Screen not found"
        );
        }

       return seatRepository.findByScreen_Id(screenId)
       .stream()
       .map(this::mapToDto)
       .toList();
    }

    private SeatResponseDTO mapToDto(Seat seat){
        SeatResponseDTO response = new SeatResponseDTO(seat.getId(),seat.getSeatNumber(),seat.getSeatType(),seat.getScreen().getId());

        return response;
    }
}
