package com.example.demo.service;


import com.example.demo.entity.*;
import com.example.demo.repo.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepo repo;

    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    public User createUser(User user) {
        return repo.save(user);
    }
}
