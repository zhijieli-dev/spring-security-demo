package com.example.service;

import com.example.dto.request.LoginRequestDTO;
import com.example.dto.request.RegisterRequestDTO;
import com.example.dto.response.JwtResponseDTO;
import com.example.dto.response.UserResponseDTO;
import com.example.entity.Role;
import com.example.entity.User;
import com.example.exception.UserException;
import com.example.exception.UserExceptionEnum;
import com.example.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO register(RegisterRequestDTO requestDTO) {
        if (userRepository.existsByUsername(requestDTO.username())) {
            throw new UserException(UserExceptionEnum.USERNAME_ALREADY_EXISTS);
        }
        if (userRepository.existsByEmail((requestDTO.email()))) {
            throw new UserException(UserExceptionEnum.EMAIL_ALREADY_EXISTS);
        }

        User user = new User();
        user.setUsername(requestDTO.username());
        user.setEmail(requestDTO.email());
        user.setPassword(passwordEncoder.encode(requestDTO.password()));
        user.setRole(Role.USER);
        user = userRepository.save(user);

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(user.getId());
        userResponseDTO.setUsername(user.getUsername());
        userResponseDTO.setEmail(user.getEmail());
        userResponseDTO.setRole(user.getRole());

        return userResponseDTO;
    }

    public JwtResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(loginRequestDTO.username(), loginRequestDTO.password());
        authentication = authenticationManager.authenticate(authentication);

        String token = jwtService.generateToken(authentication);

        JwtResponseDTO jwtResponseDTO = new JwtResponseDTO();
        jwtResponseDTO.setAccessToken(token);
        jwtResponseDTO.setTokenType("Bearer");

        return jwtResponseDTO;
    }

    public UserResponseDTO me(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UserException(UserExceptionEnum.USERNAME_NOT_FOUND));

        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(user.getId());
        userResponseDTO.setUsername(user.getUsername());
        userResponseDTO.setEmail(user.getEmail());
        userResponseDTO.setRole(user.getRole());

        return userResponseDTO;
    }
}
