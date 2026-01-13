package com.example.demo.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import com.example.demo.details.SeatBookingRequest;
import com.example.demo.entity.*;
import com.example.demo.repo.*;

@RestController
@RequestMapping("/event")
public class BookingController {

    @Autowired
    private SeatRepo seatRepo;

    @Autowired
    private EventRepo eventRepo;

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private UserRepo userRepo;

    @Transactional   
    @PostMapping("/seat/booking")
    public String bookSeats(@RequestBody SeatBookingRequest request,
                            Authentication authentication) {

        // ✅ JWT email
        String email = authentication.getName();

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Event event = eventRepo.findById(request.getEventId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        for (Long seatId : request.getSeats()) {

            Seat seat = seatRepo.findById(seatId)
                    .orElseThrow(() -> new RuntimeException("Seat not found"));

            if (seat.isBooked()) {
                throw new RuntimeException("Seat already booked");
            }

           
            seat.setBooked(true);
            seat.setBookedBy(user.getId());
            seat.setBookedUser(user.getEmail());
            seatRepo.save(seat);


            Booking booking = new Booking();
            booking.setUser(user);
            booking.setEvent(event);
            booking.setSeat(seat);
            booking.setUserEmail(user.getEmail());
            booking.setEventName(event.getName());
            booking.setBookingTime(LocalDateTime.now());

            bookingRepo.save(booking);
        }

        return "Seats booked successfully";
    }
}
