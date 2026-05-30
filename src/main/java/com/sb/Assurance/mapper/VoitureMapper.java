package com.sb.Assurance.mapper;

import com.sb.Assurance.dto.VoitureRequest;
import com.sb.Assurance.dto.VoitureResponse;
import com.sb.Assurance.entities.Voiture;
import org.springframework.stereotype.Component;

@Component
public class VoitureMapper {

    public Voiture toEntity(VoitureRequest dto) {
        Voiture v = new Voiture();
        v.setMatricule(dto.matricule());
        v.setPrix(dto.prix());
        v.setType(dto.type());
        v.setNbplace(dto.nbplace());
        v.setBgl(dto.bgl());
        v.setAssist(dto.assist());
        v.setCv(dto.cv());
        v.setMf(dto.mf());
        return v;
    }

    public VoitureResponse toDto(Voiture v) {
        Long clientId = v.getClient() != null ? v.getClient().getId() : null;
        return new VoitureResponse(
            v.getId(),
            v.getMatricule(),
            v.getPrix(),
            v.getType(),
            v.getNbplace(),
            v.getBgl(),
            v.getAssist(),
            v.getCv(),
            v.getMf(),
            clientId
        );
    }
}
