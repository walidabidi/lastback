package com.sb.Assurance.mapper;

import com.sb.Assurance.dto.AgentResponse;
import com.sb.Assurance.entities.Agent;
import org.springframework.stereotype.Component;

@Component
public class AgentMapper {

    public AgentResponse toDto(Agent agent) {
        Long agenceId = agent.getAgence() != null ? agent.getAgence().getId() : null;
        return new AgentResponse(
            agent.getId(),
            agent.getCin(),
            agent.getNom(),
            agent.getPrenom(),
            agent.getUsername(),
            agent.getActif(),
            agenceId
        );
    }
}
