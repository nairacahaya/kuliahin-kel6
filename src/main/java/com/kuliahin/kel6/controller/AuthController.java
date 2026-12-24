package com.kuliahin.kel6.controller;

import com.kuliahin.kel6.dto.LoginRequest;
import com.kuliahin.kel6.dto.ProfilResponse;
import com.kuliahin.kel6.dto.RegisterRequest;
import com.kuliahin.kel6.model.Pengguna;
import com.kuliahin.kel6.security.JwtUtil;
import com.kuliahin.kel6.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthService authService, JwtUtil jwtUtil) {
        this.authService = authService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity <Map<String, Object>> register (@Valid @RequestBody RegisterRequest request) {
        ProfilResponse profil = authService.register(request);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Registrasi berhasil.");
        response.put("data", profil);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity <Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        Pengguna pengguna = authService.login(request);
        String token = jwtUtil.generateToken(pengguna.getId(), pengguna.getEmail(), pengguna.getRole());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login berhasil.");
        response.put("token", token);
        response.put("role", pengguna.getRole());
        response.put("nama", pengguna.getNama());

        return ResponseEntity.ok(response);
    }
}
