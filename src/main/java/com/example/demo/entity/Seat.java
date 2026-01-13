package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber;
    private boolean booked;

    private Long bookedBy;
    private String bookedUser;  
    @ManyToOne
    @JoinColumn(name = "event_id")
    @JsonIgnore
    private Event event;

    public Seat() {}

    
    public Long getId() { return id; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }

    public Long getBookedBy() { return bookedBy; }
    public void setBookedBy(Long bookedBy) { this.bookedBy = bookedBy; }


    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public String getBookedUser() { return bookedUser; }
    public void setBookedUser(String bookedUser) { this.bookedUser = bookedUser; }
}
