package com.sb.Assurance.dto;

public record ClientResponse(
    Long id,
    Long cin,
    String nom,
    String prenom,
    int classe,
    int actif,
    Long agenceId
) {}
