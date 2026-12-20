package com.seatsync.booking.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;



import jakarta.persistence.*;

import com.seatsync.booking.enums.PaymentStatus;

@Entity
public class Payment {
    
    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name="booking_id",nullable = false)
    private Booking booking;

    @Column(nullable= false,precision = 10, scale = 2 )
    private BigDecimal amount;


     @Enumerated(EnumType.STRING)
@Column(nullable = false)
    private PaymentStatus status = PaymentStatus.PENDING;

     @Column(unique=true)
    private String transactionId;

    @Column(nullable  = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime completedAt;

    public Payment(){

    }

    public Payment(Booking booking ,BigDecimal amount){
        this.booking = booking;
        this.amount = amount;
       
    }

    public void setBooking(Booking booking){
        this.booking= booking;
    }

    public Booking getBooking() {
        return booking;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @PrePersist
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
   
    public Long getId(){
        return id;
    }
    

   
}
