package com.sb.Assurance.dto;

public record AgentResponse(
    Long id,
    Long cin,
    String nom,
    String prenom,
    String username,
    int actif,
    Long agenceId
) {}
