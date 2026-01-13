package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Event;
import com.example.demo.repo.EventRepo;
@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventRepo eventRepo;

    @GetMapping
    public List<Event> getAll() {
        return eventRepo.findAll();
    }

    @GetMapping("/{id}")
    public Event get(@PathVariable Long id) {
        return eventRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }
}
