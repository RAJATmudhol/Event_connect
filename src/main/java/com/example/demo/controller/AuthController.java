package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;
import com.example.demo.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User req) {
        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("User already exists");
        }

        User saved = userRepo.save(req);
        return ResponseEntity.ok(saved);
    }

   
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

		        if (!user.getPassword().equals(req.getPassword())) {
		            return ResponseEntity.badRequest().body("Invalid password");
		        }

        String token = jwtUtil.generateToken(user.getEmail());
        
        return ResponseEntity.ok(new LoginResponse(token, user.getEmail()));
    }

    public record LoginResponse(String token, String email) {}
}
