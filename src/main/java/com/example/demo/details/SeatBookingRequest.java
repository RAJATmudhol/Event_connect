package com.example.demo.details;


import java.util.List;

public class SeatBookingRequest {

   
    private Long eventId;
    private String eventName;
    private List<Long> seats; 

  

    public Long getEventId() { return eventId; }
    public void setEventId(Long eventId) { this.eventId = eventId; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public List<Long> getSeats() { return seats; }
    public void setSeats(List<Long> seats) { this.seats = seats; }
}
