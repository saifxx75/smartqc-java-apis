package com.smartqc.backend.controller;

import com.smartqc.backend.config.JwtUtil;
import com.smartqc.backend.repository.UserRepository;
import com.smartqc.backend.entity.User;
import com.smartqc.backend.dto.JwtRequest;
import com.smartqc.backend.service.JwtUserDetailsService;
import com.smartqc.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired private AuthenticationManager authManager;
    @Autowired private JwtUserDetailsService userDetailsService;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserService userService;

    @PostMapping("/auth/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody JwtRequest request) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        final String token = jwtUtil.generateToken(userDetails.getUsername());
        Map<String, Object> response = new HashMap<>();
        response.put("status", 200);
        response.put("message", "Login Successful");
        response.put("token", token);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAllusers")
    public List<User> getAll() {
        return userService.getAll();
    }

    @GetMapping("/getUserByUserId/{id}")
    public ResponseEntity<?> getUserByUserId(@PathVariable Long id) {
        User user = userService.getUserById(id);

        Map<String, Object> response = new HashMap<>();
        response.put("status", 200);
        response.put("message", "User fetched successfully");
        response.put("data", user);

        return ResponseEntity.ok(response);
    }
}
