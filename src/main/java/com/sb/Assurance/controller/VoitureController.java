package com.sb.Assurance.controller;

import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.VoitureRequest;
import com.sb.Assurance.dto.VoitureResponse;
import com.sb.Assurance.service.VoitureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Voiture", description = "Gestion des véhicules assurés")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/voiture")
@RequiredArgsConstructor
public class VoitureController {

    private final VoitureService voitureService;

    @Operation(summary = "Lister toutes les voitures")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping
    public ResponseEntity<List<VoitureResponse>> findAll() {
        return ResponseEntity.ok(voitureService.findAll());
    }

    @Operation(summary = "Ajouter une voiture à un client (par CIN)")
    @PreAuthorize("hasAuthority('User')")
    @PostMapping("/{cinClient}")
    public ResponseEntity<MessageResponse> save(
            @Valid @RequestBody VoitureRequest request,
            @Parameter(description = "CIN du client") @PathVariable Long cinClient) {
        return ResponseEntity.ok(voitureService.save(request, cinClient));
    }

    @Operation(summary = "Modifier une voiture")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/{idVoiture}/{cinClient}")
    public ResponseEntity<MessageResponse> update(
            @Valid @RequestBody VoitureRequest request,
            @PathVariable Long idVoiture,
            @PathVariable Long cinClient) {
        return ResponseEntity.ok(voitureService.update(request, idVoiture, cinClient));
    }

    @Operation(summary = "Trouver une voiture par ID")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/{id}")
    public ResponseEntity<VoitureResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(voitureService.findById(id));
    }

    @Operation(summary = "Supprimer une voiture")
    @PreAuthorize("hasAuthority('User')")
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> delete(@PathVariable Long id) {
        return ResponseEntity.ok(voitureService.delete(id));
    }

    @Operation(summary = "Calculer la prime d'assurance (par matricule)")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/calcul/{matricule}")
    public ResponseEntity<Double> calculPrime(
            @Parameter(description = "Matricule de la voiture") @PathVariable String matricule) {
        return ResponseEntity.ok(voitureService.calculPrime(matricule));
    }
}
