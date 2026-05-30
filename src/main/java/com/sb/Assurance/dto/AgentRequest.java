package com.sb.Assurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AgentRequest(
    @NotNull  Long cin,
    @NotBlank String nom,
    @NotBlank String prenom,
    @NotBlank String username,
    @NotBlank String password
) {}
