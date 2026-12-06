package com.sifeware.billsSplit.service;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sifeware.billsSplit.dao.UserRepo;
import com.sifeware.billsSplit.model.LoginRQ;
import com.sifeware.billsSplit.model.RegisterRQ;
import com.sifeware.billsSplit.model.User;

import java.time.Duration;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepository;
    private final AuthenticationManager authenticationManager;

    public String authenticate(LoginRQ request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();

        return jwtService.generateToken(user);
    }

    public ResponseEntity<?> register(RegisterRQ request, HttpServletResponse response) {

        // Create and save the user
        var user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);

        var jwtToken = jwtService.generateToken(user);

        ResponseCookie cookie = ResponseCookie.from("accessToken", jwtToken)
                .httpOnly(true)
                .secure(false) // Set to true for production (use false in dev)
                .path("/")
                .sameSite("Strict")
                .maxAge(Duration.ofMinutes(30))
                .build();

        response.setHeader("Set-Cookie", cookie.toString());

        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }

}
