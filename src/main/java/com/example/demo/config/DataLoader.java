package com.example.demo.config;

import com.example.demo.entity.Event;
import com.example.demo.entity.Seat;
import com.example.demo.repo.EventRepo;
import com.example.demo.repo.SeatRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final EventRepo eventRepo;
    private final SeatRepo seatRepo;

    public DataLoader(EventRepo eventRepo, SeatRepo seatRepo) {
        this.eventRepo = eventRepo;
        this.seatRepo = seatRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (eventRepo.count() > 0) return; 

        String[] eventNames = {"Event A", "Event B", "Event C", "Event D", "Event E"};

        for (String name : eventNames) {
            Event event = new Event(name, "Location " + name, "10:00 AM");
            eventRepo.save(event);

           
            List<Seat> seats = new ArrayList<>();
            for (int i = 1; i <= 8; i++) {
                Seat seat = new Seat();
                seat.setSeatNumber("Seat-" + i);
                seat.setBooked(false);
                seat.setEvent(event);
                seats.add(seat);
            }
            seatRepo.saveAll(seats);
            event.setSeats(seats);
            eventRepo.save(event);
        }

        System.out.println("✅ 5 Events with seats created on startup!");
    }
}
