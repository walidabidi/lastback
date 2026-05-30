package com.sb.Assurance.service;

import com.sb.Assurance.dto.AgentResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.SignupRequest;
import com.sb.Assurance.entities.Agent;
import com.sb.Assurance.entities.Agence;
import com.sb.Assurance.entities.ERole;
import com.sb.Assurance.exception.DuplicateResourceException;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.mapper.AgentMapper;
import com.sb.Assurance.repository.AgenceRepository;
import com.sb.Assurance.repository.AgentRepository;
import com.sb.Assurance.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AgentServiceImpl implements AgentService {

    private static final Logger log = LoggerFactory.getLogger(AgentServiceImpl.class);

    private static final MessageResponse SUCCESS =
        new MessageResponse(true, "Succès", "Opération réalisée avec succès.");

    private final AgentRepository agentRepository;
    private final AgenceRepository agenceRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AgentMapper agentMapper;

    @Override
    @Transactional
    public MessageResponse registerInAgence(Long agenceId, SignupRequest request) {
        if (agentRepository.existsByUsername(request.username())) {
            throw new DuplicateResourceException("Ce nom d'utilisateur est déjà pris !");
        }
        Agence agence = agenceRepository.findById(agenceId)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + agenceId));

        var role = roleRepository.findByName(ERole.User)
            .orElseThrow(() -> new ResourceNotFoundException("Rôle 'User' introuvable."));

        Agent agent = new Agent(
            request.cin(), request.nom(), request.prenom(),
            request.username(), passwordEncoder.encode(request.password())
        );
        agent.setRoles(Set.of(role));
        agent.setActif(1);
        agent.setAgence(agence);
        agentRepository.save(agent);
        log.info("Agent enregistré — username={}, agence={}", request.username(), agenceId);
        return new MessageResponse(true, "Succès", "Agent enregistré avec succès.");
    }

    @Override
    @Transactional
    public MessageResponse update(Long id, Long agenceId, Agent agent) {
        agentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Agent introuvable — id=" + id));
        Agence agence = agenceRepository.findById(agenceId)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + agenceId));
        agent.setId(id);
        agent.setActif(1);
        agent.setAgence(agence);
        agentRepository.save(agent);
        log.info("Agent mis à jour — id={}", id);
        return SUCCESS;
    }

    @Override
    @Transactional
    public MessageResponse bloquer(Long id) {
        return setActif(id, 0, "bloqué");
    }

    @Override
    @Transactional
    public MessageResponse debloquer(Long id) {
        return setActif(id, 1, "débloqué");
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> findAllActive() {
        return agentRepository.findAllDebloquer().stream()
            .map(agentMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> findAllBlocked() {
        return agentRepository.findAllBloquer().stream()
            .map(agentMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AgentResponse findById(Long id) {
        return agentRepository.findById(id)
            .map(agentMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Agent introuvable — id=" + id));
    }

    // ── private helpers ──────────────────────────────────────────────────────

    private MessageResponse setActif(Long id, int actif, String action) {
        Agent agent = agentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Agent introuvable — id=" + id));
        agent.setActif(actif);
        agentRepository.save(agent);
        log.info("Agent {} — id={}", action, id);
        return SUCCESS;
    }
}
