package com.sb.Assurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record SignupRequest(
    @NotBlank String username,
    @NotBlank String password,
    @NotNull  Long cin,
    @NotBlank String nom,
    @NotBlank String prenom,
    Set<String> role
) {}
