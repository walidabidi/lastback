package com.sb.Assurance.controller;

import com.sb.Assurance.dto.JwtResponse;
import com.sb.Assurance.dto.LoginRequest;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.SignupRequest;
import com.sb.Assurance.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Authentification", description = "Inscription et connexion (JWT)")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Connexion — retourne un token JWT")
    @PostMapping("/signin")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @Operation(summary = "Inscription Admin (premier compte)")
    @PostMapping("/signup")
    public ResponseEntity<MessageResponse> registerAdmin(@Valid @RequestBody SignupRequest request) {
        return ResponseEntity.ok(authService.registerAdmin(request));
    }
}
