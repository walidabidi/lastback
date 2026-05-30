package com.sb.Assurance.controller;

import com.sb.Assurance.dto.AgentResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.SignupRequest;
import com.sb.Assurance.entities.Agent;
import com.sb.Assurance.service.AgentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Agent", description = "Gestion des agents par agence")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/agent")
@RequiredArgsConstructor
public class AgentController {

    private final AgentService agentService;

    @Operation(summary = "Créer un agent dans une agence [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PostMapping("/{idAgence}")
    public ResponseEntity<MessageResponse> register(@PathVariable Long idAgence,
                                                    @Valid @RequestBody SignupRequest request) {
        return ResponseEntity.ok(agentService.registerInAgence(idAgence, request));
    }

    @Operation(summary = "Modifier un agent [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/{id}/{idAgence}")
    public ResponseEntity<MessageResponse> update(@PathVariable Long id,
                                                  @PathVariable Long idAgence,
                                                  @RequestBody Agent agent) {
        return ResponseEntity.ok(agentService.update(id, idAgence, agent));
    }

    @Operation(summary = "Bloquer un agent [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/bloquer/{id}")
    public ResponseEntity<MessageResponse> bloquer(@PathVariable Long id) {
        return ResponseEntity.ok(agentService.bloquer(id));
    }

    @Operation(summary = "Débloquer un agent [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @PutMapping("/debloquer/{id}")
    public ResponseEntity<MessageResponse> debloquer(@PathVariable Long id) {
        return ResponseEntity.ok(agentService.debloquer(id));
    }

    @Operation(summary = "Lister les agents bloqués [Admin]")
    @PreAuthorize("hasAuthority('Admin')")
    @GetMapping("/bloquer")
    public ResponseEntity<List<AgentResponse>> findAllBlocked() {
        return ResponseEntity.ok(agentService.findAllBlocked());
    }

    @Operation(summary = "Lister les agents actifs")
    @GetMapping
    public ResponseEntity<List<AgentResponse>> findAllActive() {
        return ResponseEntity.ok(agentService.findAllActive());
    }

    @Operation(summary = "Trouver un agent par ID")
    @GetMapping("/{id}")
    public ResponseEntity<AgentResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(agentService.findById(id));
    }
}
