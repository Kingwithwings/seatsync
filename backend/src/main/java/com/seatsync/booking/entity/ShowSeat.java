package com.seatsync.booking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import com.seatsync.booking.enums.SeatStatus;


@Entity
@Table(name = "show_seats",
       uniqueConstraints = {
           @UniqueConstraint(
               columnNames = {"show_id", "seat_id"}
           )
       }
)
public class ShowSeat {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(
        fetch = FetchType.LAZY,
        optional = false
    )
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    @ManyToOne(
        fetch = FetchType.LAZY,
        optional = false
    )
    @JoinColumn(name = "seat_id", nullable = false)
    private Seat seat;

    @Enumerated(EnumType.STRING)
@Column(nullable = false)
private SeatStatus status = SeatStatus.AVAILABLE;
    

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public ShowSeat() {
    }

    public ShowSeat(Show show, Seat seat, BigDecimal price) {
    this.show = show;
    this.seat = seat;
    this.price = price;
}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }


}
