package com.sb.Assurance.controller;

import com.sb.Assurance.service.CalculService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Calcul Privée", description = "Calcul de prime pour voiture privée")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/calcul")
@RequiredArgsConstructor
public class CalculController {

    private final CalculService calculService;

    @Operation(summary = "Calculer la prime voiture privée [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/calculPayer/{cv}/{MF}/{voiture}/{classe}/{nbplace}/{BGL}/{Assis}")
    public ResponseEntity<Double> calculApayer(
            @PathVariable int cv,
            @PathVariable int MF,
            @PathVariable int voiture,
            @PathVariable int classe,
            @PathVariable int nbplace,
            @PathVariable int BGL,
            @PathVariable int Assis) {
        return ResponseEntity.ok(calculService.calculApayer(cv, MF, voiture, classe, nbplace, BGL, Assis));
    }
}
