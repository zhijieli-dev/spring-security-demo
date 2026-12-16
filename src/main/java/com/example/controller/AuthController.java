package com.example.controller;

import com.example.dto.request.LoginRequestDTO;
import com.example.dto.request.RegisterRequestDTO;
import com.example.dto.response.JwtResponseDTO;
import com.example.dto.response.UserResponseDTO;
import com.example.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody @Valid RegisterRequestDTO requestDTO) {
        UserResponseDTO userResponseDTO = authService.register(requestDTO);
        return ResponseEntity.ok(userResponseDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDTO> login(@RequestBody @Valid LoginRequestDTO loginRequestDTO) {
        JwtResponseDTO jwtResponseDTO = authService.login(loginRequestDTO);
        return ResponseEntity.ok(jwtResponseDTO);
    }

    @GetMapping("me")
    public ResponseEntity<UserResponseDTO> me(Authentication authentication) {
        UserResponseDTO userResponseDTO = authService.me(authentication.getName());
        return ResponseEntity.ok(userResponseDTO);
    }
}
