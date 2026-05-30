package com.sb.Assurance.service;

import com.sb.Assurance.dto.ClientRequest;
import com.sb.Assurance.dto.ClientResponse;
import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.entities.Agence;
import com.sb.Assurance.entities.Client;
import com.sb.Assurance.exception.DuplicateResourceException;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.mapper.ClientMapper;
import com.sb.Assurance.repository.AgenceRepository;
import com.sb.Assurance.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private static final Logger log = LoggerFactory.getLogger(ClientServiceImpl.class);

    private static final MessageResponse SUCCESS =
        new MessageResponse(true, "Succès", "Opération réalisée avec succès.");

    private final ClientRepository clientRepository;
    private final AgenceRepository agenceRepository;
    private final ClientMapper clientMapper;

    @Override
    @Transactional
    public MessageResponse save(ClientRequest request, Long agenceId) {
        clientRepository.findByCin(request.cin()).ifPresent(c -> {
            throw new DuplicateResourceException("Un client avec ce CIN existe déjà !");
        });
        Agence agence = agenceRepository.findById(agenceId)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + agenceId));
        Client client = clientMapper.toEntity(request);
        client.setAgence(agence);
        client.setActif(1);
        clientRepository.save(client);
        log.info("Client créé — cin={}", request.cin());
        return SUCCESS;
    }

    @Override
    @Transactional
    public MessageResponse update(Long id, Long agenceId, ClientRequest request) {
        Client client = clientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Client introuvable — id=" + id));
        Agence agence = agenceRepository.findById(agenceId)
            .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable — id=" + agenceId));
        client.setCin(request.cin());
        client.setNom(request.nom());
        client.setPrenom(request.prenom());
        client.setClasse(request.classe());
        client.setAgence(agence);
        clientRepository.save(client);
        log.info("Client mis à jour — id={}", id);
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
    public List<ClientResponse> findAllActive() {
        return clientRepository.findAllDebloquer().stream()
            .map(clientMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponse> findAllBlocked() {
        return clientRepository.findAllBloquer().stream()
            .map(clientMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponse findById(Long id) {
        return clientRepository.findById(id)
            .map(clientMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Client introuvable — id=" + id));
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponse findByCin(Long cin) {
        return clientRepository.findByCin(cin)
            .map(clientMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Client introuvable — cin=" + cin));
    }

    // ── private ──────────────────────────────────────────────────────────────

    private MessageResponse setActif(Long id, int actif, String action) {
        Client client = clientRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Client introuvable — id=" + id));
        client.setActif(actif);
        clientRepository.save(client);
        log.info("Client {} — id={}", action, id);
        return SUCCESS;
    }
}
