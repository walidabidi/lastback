package com.sb.Assurance.mapper;

import com.sb.Assurance.dto.ClientRequest;
import com.sb.Assurance.dto.ClientResponse;
import com.sb.Assurance.entities.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequest dto) {
        Client client = new Client();
        client.setCin(dto.cin());
        client.setNom(dto.nom());
        client.setPrenom(dto.prenom());
        client.setClasse(dto.classe());
        return client;
    }

    public ClientResponse toDto(Client client) {
        Long agenceId = client.getAgence() != null ? client.getAgence().getId() : null;
        return new ClientResponse(
            client.getId(),
            client.getCin(),
            client.getNom(),
            client.getPrenom(),
            client.getClasse(),
            client.getActif(),
            agenceId
        );
    }
}
