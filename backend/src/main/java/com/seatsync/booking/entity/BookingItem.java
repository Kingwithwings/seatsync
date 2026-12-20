package com.seatsync.booking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "booking_items",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"booking_id","show_seat_id"}
        )
    }
)
public class BookingItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="booking_id",nullable= false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name=  "show_seat_id",nullable = false)
    private ShowSeat showSeat;

     @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public BookingItem(){

    }
     public BookingItem(Booking booking, ShowSeat showSeat, BigDecimal price) {
        this.booking = booking;
        this.showSeat = showSeat;
        this.price = price;
     }
     public Booking getBooking() {
        return booking;
    }
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    public ShowSeat getShowSeat() {
        return showSeat;
    }
    public void setShowSeat(ShowSeat showSeat) {
        this.showSeat = showSeat;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Long getId(){
        return id;
    }
    
     
}
