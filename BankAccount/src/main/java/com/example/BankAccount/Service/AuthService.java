package com.example.BankAccount.Service;

import com.example.BankAccount.DTOs.LoginRequest;
import com.example.BankAccount.DTOs.RegisterRequest;
import com.example.BankAccount.Model.Role;
import com.example.BankAccount.Model.User;
import com.example.BankAccount.Repository.UserRepository;
import com.example.BankAccount.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired private AuthenticationManager authManager;
    @Autowired private UserRepository userRepo;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    public String registerUser(RegisterRequest req) {
        Optional<User> exists = userRepo.findByUsername(req.getUsername());
        if (exists.isPresent()) return "Username already taken";

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(req.getRole() == null ? Role.USER : req.getRole());

        userRepo.save(user);
        return "Registered successfully with role: " + user.getRole();
    }

    public String loginUser(LoginRequest req) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );

        User user = userRepo.findByUsername(req.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return jwtUtil.generateToken(user.getUsername(), user.getRole().name());
    }
}
