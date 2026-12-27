package com.seatsync.booking.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.seatsync.booking.dto.ShowRequestDTO;
import com.seatsync.booking.dto.ShowResponseDTO;
import com.seatsync.booking.dto.ShowSeatResponseDTO;
import com.seatsync.booking.entity.Movie;
import com.seatsync.booking.entity.Screen;
import com.seatsync.booking.entity.Seat;
import com.seatsync.booking.entity.Show;
import com.seatsync.booking.entity.ShowSeat;
import com.seatsync.booking.enums.SeatStatus;
import com.seatsync.booking.enums.SeatType;
import com.seatsync.booking.repository.MovieRepository;
import com.seatsync.booking.repository.ScreenRepository;
import com.seatsync.booking.repository.SeatRepository;
import com.seatsync.booking.repository.ShowRepository;
import com.seatsync.booking.repository.ShowSeatRepository;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ShowService {
    
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
private final ShowSeatRepository showSeatRepository;

    public ShowService(MovieRepository movieRepository,ScreenRepository screenRepository,ShowRepository showRepository,SeatRepository seatRepository,ShowSeatRepository showSeatRepository){
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.showSeatRepository = showSeatRepository;
    }

    @Transactional
    public ShowResponseDTO createShow(ShowRequestDTO request){
       
       Movie movie = movieRepository.findById(request.getMovieId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Movie not found"));
       
        Screen screen = screenRepository.findByIdForUpdate(request.getScreenId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Screen not found"));

        LocalDateTime endTime = request.getStartTime().plusMinutes(
             movie.getDurationMinutes()
        );

        if(showRepository.existsByScreen_IdAndStartTimeLessThanAndEndTimeGreaterThan(
             request.getScreenId(),
             endTime,
             request.getStartTime()
    
        ))
        {
            throw new ResponseStatusException(
                      HttpStatus.CONFLICT,
                      "Another show is scheduled during this time");
        }

               List<Seat> seats = seatRepository.findByScreen_Id(
          request.getScreenId()
       );

        if (seats.isEmpty()) {
             throw new ResponseStatusException(
                       HttpStatus.BAD_REQUEST,
                      "Cannot create a show in a screen without seats"
            );
        }

       Show show = new Show();
       show.setMovie(movie);
       show.setScreen(screen);
       show.setStartTime(request.getStartTime());
       show.setEndTime(endTime);

       Show savedShow = showRepository.save(show);

      



List<ShowSeat> showSeats = new ArrayList<>();

for (Seat seat : seats) {
    ShowSeat showSeat = new ShowSeat();

    showSeat.setShow(savedShow);
    showSeat.setSeat(seat);
    showSeat.setStatus(SeatStatus.AVAILABLE);
    // showSeat.setPrice(request.getBasePrice());

    BigDecimal price = request.getBasePrice();

    if (seat.getSeatType() == SeatType.PREMIUM) {
        price = price.multiply(new BigDecimal("1.5"));
    }
    if (seat.getSeatType() == SeatType.RECLINER) {
        price = price.multiply(new BigDecimal("2.5"));
    }

    showSeat.setPrice(price.setScale(2, RoundingMode.HALF_UP));

    showSeats.add(showSeat);
}

    showSeatRepository.saveAll(showSeats);

       return mapToDto(savedShow);

    }

    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getAllShows(){
      return showRepository.findAll().stream().map(this::mapToDto).toList();
    }

    @Transactional(readOnly = true)
    public ShowResponseDTO getShowById(Long id){
        Show show = showRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"show not found"));
        return mapToDto(show);
    }

   @Transactional(readOnly = true)
public List<ShowResponseDTO> getShowsByMovieId(Long movieId) {

    if (!movieRepository.existsById(movieId)) {
        throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Movie not found"
        );
    }

    return showRepository.findAllByMovieId(movieId)
        .stream()
        .map(this::mapToDto)
        .toList();
}

     @Transactional(readOnly = true)
    public List<ShowSeatResponseDTO> getSeatsByShowId(Long showId){
        if(!showRepository.existsById(showId)){
             throw new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Movie not found"
        );
        }
         return showSeatRepository.findAllByShowId(showId)
        .stream()
        .map(this::mapToDto2)
        .toList();
    }

    private ShowResponseDTO mapToDto(Show show){
        ShowResponseDTO response = new ShowResponseDTO(show.getId(),show.getMovie().getId(),show.getMovie().getTitle(),show.getScreen().getId(),show.getScreen().getName(),show.getStartTime(),show.getEndTime());
        return response;
    }

    private ShowSeatResponseDTO mapToDto2(ShowSeat showSeat){
        ShowSeatResponseDTO response = new ShowSeatResponseDTO();
        response.setId(showSeat.getId());
        response.setSeatId(showSeat.getSeat().getId());
        response.setSeatNumber(showSeat.getSeat().getSeatNumber());
        response.setSeatType(showSeat.getSeat().getSeatType());
        response.setStatus(showSeat.getStatus());
        response.setPrice(showSeat.getPrice());
        return response;
    }

    
}
