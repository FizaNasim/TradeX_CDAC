package com.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import com.backend.dto.LoginRequestDTO;
import com.backend.dto.LoginResponseDTO;
import com.backend.entities.User;
import com.backend.repository.UserRepository;
import com.backend.security.JwtUtil;
import com.backend.service.LoggerService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LoggerService loggerService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user);

        // Send log to .NET Logger Service
        loggerService.log(
                "INFO",
                "Auth Service",
                "User logged in : " + user.getEmail()
        );

        return ResponseEntity.ok(
                new LoginResponseDTO(
                        token,
                        user.getRole().name(),
                        user.getId()
                )
        );
    }
}