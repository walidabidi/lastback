package com.sb.Assurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClientRequest(
    @NotNull  Long cin,
    @NotBlank String nom,
    @NotBlank String prenom,
    @NotNull  Integer classe
) {}
