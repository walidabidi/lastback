package com.sb.Assurance.dto;

import com.sb.Assurance.entities.Typevoiture;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VoitureRequest(
    @NotBlank String matricule,
    @NotNull  Double prix,
    @NotNull  Typevoiture type,
    @NotNull  Integer nbplace,
    @NotNull  Integer bgl,
    @NotNull  Integer assist,
    @NotNull  Integer cv,
    @NotNull  Integer mf
) {}
