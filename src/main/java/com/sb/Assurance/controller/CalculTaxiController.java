package com.sb.Assurance.controller;

import com.sb.Assurance.service.CalculTaxiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Calcul Taxi", description = "Calcul de prime pour taxi")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/calculTaxi")
@RequiredArgsConstructor
public class CalculTaxiController {

    private final CalculTaxiService taxiService;

    @Operation(summary = "Calculer la prime taxi [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/calculPayer/{MF}/{voiture}/{classe}/{nbplace}/{BGL}/{Assis}")
    public ResponseEntity<Double> calculApayer(
            @PathVariable int MF,
            @PathVariable int voiture,
            @PathVariable int classe,
            @PathVariable int nbplace,
            @PathVariable int BGL,
            @PathVariable int Assis) {
        return ResponseEntity.ok(taxiService.calculApayer(MF, voiture, classe, nbplace, BGL, Assis));
    }
}
