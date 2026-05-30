package com.sb.Assurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AgenceRequest(
    @NotNull  Long code,
    @NotBlank String local,
    @NotBlank String nom,
    @NotBlank String prenom,
    @NotBlank String tel,
    @NotBlank String email
) {}
