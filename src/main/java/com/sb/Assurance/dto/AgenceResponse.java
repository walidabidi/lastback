package com.sb.Assurance.dto;

public record AgenceResponse(
    Long id,
    Long code,
    String local,
    String nom,
    String prenom,
    String tel,
    String email,
    int actif
) {}
