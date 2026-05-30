package com.sb.Assurance.controller;

import com.sb.Assurance.dto.AgenceRequest;
import com.sb.Assurance.dto.AgenceResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.service.AgenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Agence", description = "Gestion des agences d'assurance")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/agence")
@RequiredArgsConstructor
public class AgenceController {

    private final AgenceService agenceService;

    @Operation(summary = "Créer une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PostMapping
    public ResponseEntity<MessageResponse> save(@Valid @RequestBody AgenceRequest request) {
        return ResponseEntity.ok(agenceService.save(request));
    }

    @Operation(summary = "Modifier une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/{id}")
    public ResponseEntity<MessageResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody AgenceRequest request) {
        return ResponseEntity.ok(agenceService.update(id, request));
    }

    @Operation(summary = "Fermer une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/fermer/{id}")
    public ResponseEntity<MessageResponse> fermer(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.fermer(id));
    }

    @Operation(summary = "Ouvrir une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/ouvrir/{id}")
    public ResponseEntity<MessageResponse> ouvrir(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.ouvrir(id));
    }

    @Operation(summary = "Lister les agences fermées [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @GetMapping("/bloquer")
    public ResponseEntity<List<AgenceResponse>> findAllClosed() {
        return ResponseEntity.ok(agenceService.findAllClosed());
    }

    @Operation(summary = "Lister les agences ouvertes")
    @GetMapping
    public ResponseEntity<List<AgenceResponse>> findAllOpen() {
        return ResponseEntity.ok(agenceService.findAllOpen());
    }

    @Operation(summary = "Trouver une agence par ID")
    @GetMapping("/{id}")
    public ResponseEntity<AgenceResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.findById(id));
    }
}
