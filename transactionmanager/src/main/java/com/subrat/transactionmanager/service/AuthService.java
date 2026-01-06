package com.subrat.transactionmanager.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.subrat.transactionmanager.dto.LoginRequest;
import com.subrat.transactionmanager.dto.RegisterRequest;
import com.subrat.transactionmanager.entity.User;
import com.subrat.transactionmanager.repository.UserRepository;
import com.subrat.transactionmanager.security.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil,
            AuthenticationManager authenticationManager) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    // ✅ REGISTER
    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setEmail(request.getEmail());

        // 🔐 BCrypt encryption
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
    }

    // ✅ LOGIN (THIS WAS THE REAL ISSUE)
    public String login(LoginRequest request) {

        // 🔐 This line is MANDATORY
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        // ✅ Generate JWT only if authentication succeeds
        return jwtUtil.generateToken(request.getEmail());
    }
}
