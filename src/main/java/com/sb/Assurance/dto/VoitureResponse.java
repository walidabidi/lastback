package com.sb.Assurance.dto;

import com.sb.Assurance.entities.Typevoiture;

public record VoitureResponse(
    Long id,
    String matricule,
    double prix,
    Typevoiture type,
    int nbplace,
    int bgl,
    int assist,
    int cv,
    int mf,
    Long clientId
) {}
