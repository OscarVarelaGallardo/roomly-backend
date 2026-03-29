package com.roomly.app.security.service;

import com.roomly.app.exceptions.EmailAlreadyExistsException;
import com.roomly.app.exceptions.InvalidCredentialsException;
import com.roomly.app.security.dto.AuthResponse;
import com.roomly.app.security.dto.LoginRequest;
import com.roomly.app.security.dto.RegisterRequest;
import com.roomly.app.users.model.User;
import com.roomly.app.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {

        boolean alreadyRegister = isRegistered(request.getEmail());
        if(alreadyRegister){
            throw new EmailAlreadyExistsException("Email already registered");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        boolean isValidPassword = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!isValidPassword) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(token);
    }
    public boolean isRegistered(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}
