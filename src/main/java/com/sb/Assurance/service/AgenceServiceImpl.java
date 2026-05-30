package com.sb.Assurance.service;

import com.sb.Assurance.dto.AgenceRequest;
import com.sb.Assurance.dto.AgenceResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.entities.Agence;
import com.sb.Assurance.exception.DuplicateResourceException;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.mapper.AgenceMapper;
import com.sb.Assurance.repository.AgenceRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements AgenceService {

    private static final Logger log = LoggerFactory.getLogger(AgenceServiceImpl.class);

    private static final MessageResponse SUCCESS =
        new MessageResponse(true, "Succès", "Opération réalisée avec succès.");

    private final AgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    @Transactional
    public MessageResponse save(AgenceRequest request) {
        agenceRepository.findByCode(request.code()).ifPresent(a -> {
            throw new DuplicateResourceException("Cette agence existe déjà !");
        });
        Agence agence = agenceMapper.toEntity(request);
        agence.setActif(1);
        agenceRepository.save(agence);
        log.info("Agence créée — code={}", request.code());
        return SUCCESS;
    }

    @Override
    @Transactional
    public MessageResponse update(Long id, AgenceRequest request) {
        Agence agence = agenceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + id));
        agence.setCode(request.code());
        agence.setLocal(request.local());
        agence.setNom(request.nom());
        agence.setPrenom(request.prenom());
        agence.setTel(request.tel());
        agence.setEmail(request.email());
        agenceRepository.save(agence);
        log.info("Agence mise à jour — id={}", id);
        return SUCCESS;
    }

    @Override
    @Transactional
    public MessageResponse fermer(Long id) {
        return setActif(id, 0, "fermée");
    }

    @Override
    @Transactional
    public MessageResponse ouvrir(Long id) {
        return setActif(id, 1, "ouverte");
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceResponse> findAllOpen() {
        return agenceRepository.findAllDebloquer().stream()
            .map(agenceMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceResponse> findAllClosed() {
        return agenceRepository.findAllBloquer().stream()
            .map(agenceMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AgenceResponse findById(Long id) {
        return agenceRepository.findById(id)
            .map(agenceMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + id));
    }

    // ── private helpers ──────────────────────────────────────────────────────

    private MessageResponse setActif(Long id, int actif, String action) {
        Agence agence = agenceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + id));
        agence.setActif(actif);
        agenceRepository.save(agence);
        log.info("Agence {} — id={}", action, id);
        return SUCCESS;
    }
}
