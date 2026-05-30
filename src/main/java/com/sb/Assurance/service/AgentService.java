package com.sb.Assurance.service;

import com.sb.Assurance.dto.AgentResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.SignupRequest;
import com.sb.Assurance.entities.Agent;

import java.util.List;

public interface AgentService {
    MessageResponse registerInAgence(Long agenceId, SignupRequest request);
    MessageResponse update(Long id, Long agenceId, Agent agent);
    MessageResponse bloquer(Long id);
    MessageResponse debloquer(Long id);
    List<AgentResponse> findAllActive();
    List<AgentResponse> findAllBlocked();
    AgentResponse findById(Long id);
}
