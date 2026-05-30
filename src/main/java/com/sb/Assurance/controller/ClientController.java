package com.sb.Assurance.controller;

import com.sb.Assurance.dto.ClientRequest;
import com.sb.Assurance.dto.ClientResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Client", description = "Gestion des clients")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/client")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @Operation(summary = "Créer un client (par ID agence) [User]")
    @PreAuthorize("hasAuthority('User')")
    @PostMapping("/{idAgence}")
    public ResponseEntity<MessageResponse> save(@PathVariable Long idAgence,
                                                @Valid @RequestBody ClientRequest request) {
        return ResponseEntity.ok(clientService.save(request, idAgence));
    }

    @Operation(summary = "Modifier un client [User]")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/{id}/{idAgence}")
    public ResponseEntity<MessageResponse> update(@PathVariable Long id,
                                                  @PathVariable Long idAgence,
                                                  @Valid @RequestBody ClientRequest request) {
        return ResponseEntity.ok(clientService.update(id, idAgence, request));
    }

    @Operation(summary = "Lister les clients actifs")
    @GetMapping
    public ResponseEntity<List<ClientResponse>> findAllActive() {
        return ResponseEntity.ok(clientService.findAllActive());
    }

    @Operation(summary = "Lister les clients bloqués [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/bloquer")
    public ResponseEntity<List<ClientResponse>> findAllBlocked() {
        return ResponseEntity.ok(clientService.findAllBlocked());
    }

    @Operation(summary = "Trouver un client par ID [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.findById(id));
    }

    @Operation(summary = "Trouver un client par CIN [User]")
    @PreAuthorize("hasAuthority('User')")
    @GetMapping("/cin/{cin}")
    public ResponseEntity<ClientResponse> findByCin(@PathVariable Long cin) {
        return ResponseEntity.ok(clientService.findByCin(cin));
    }

    @Operation(summary = "Bloquer un client [User]")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/bloquer/{id}")
    public ResponseEntity<MessageResponse> bloquer(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.bloquer(id));
    }

    @Operation(summary = "Débloquer un client [User]")
    @PreAuthorize("hasAuthority('User')")
    @PutMapping("/debloquer/{id}")
    public ResponseEntity<MessageResponse> debloquer(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.debloquer(id));
    }
}
