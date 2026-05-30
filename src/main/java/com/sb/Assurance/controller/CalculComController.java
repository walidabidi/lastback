package com.sb.Assurance.controller;

import com.sb.Assurance.service.CalculCommercialeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Calcul Commerciale", description = "Calcul de prime pour voiture commerciale")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/calculcommerciale")
@RequiredArgsConstructor
public class CalculComController {

    private final CalculCommercialeService commercialeService;

    @Operation(summary = "Calculer la prime voiture commerciale [User]")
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
        return ResponseEntity.ok(commercialeService.calculApayer(cv, MF, voiture, classe, nbplace, BGL, Assis));
    }
}
