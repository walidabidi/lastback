package com.sb.Assurance.mapper;

import com.sb.Assurance.dto.AgenceRequest;
import com.sb.Assurance.dto.AgenceResponse;
import com.sb.Assurance.entities.Agence;
import org.springframework.stereotype.Component;

@Component
public class AgenceMapper {

    public Agence toEntity(AgenceRequest dto) {
        Agence agence = new Agence();
        agence.setCode(dto.code());
        agence.setLocal(dto.local());
        agence.setNom(dto.nom());
        agence.setPrenom(dto.prenom());
        agence.setTel(dto.tel());
        agence.setEmail(dto.email());
        return agence;
    }

    public AgenceResponse toDto(Agence agence) {
        return new AgenceResponse(
            agence.getId(),
            agence.getCode(),
            agence.getLocal(),
            agence.getNom(),
            agence.getPrenom(),
            agence.getTel(),
            agence.getEmail(),
            agence.getActif()
        );
    }
}
