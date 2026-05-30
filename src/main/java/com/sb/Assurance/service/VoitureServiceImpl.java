package com.sb.Assurance.service;

import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.VoitureRequest;
import com.sb.Assurance.dto.VoitureResponse;
import com.sb.Assurance.entities.Client;
import com.sb.Assurance.entities.Voiture;
import com.sb.Assurance.exception.DuplicateResourceException;
import com.sb.Assurance.exception.ResourceNotFoundException;
import com.sb.Assurance.mapper.VoitureMapper;
import com.sb.Assurance.repository.ClientRepository;
import com.sb.Assurance.repository.VoitureRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoitureServiceImpl implements VoitureService {

    private static final Logger log = LoggerFactory.getLogger(VoitureServiceImpl.class);

    private static final MessageResponse SUCCESS =
        new MessageResponse(true, "Succès", "Opération réalisée avec succès.");

    private final VoitureRepository voitureRepository;
    private final ClientRepository clientRepository;
    private final VoitureMapper voitureMapper;
    private final CalculServiceImpl calculService;
    private final CalculCommercialeServiceImpl calculComService;
    private final CalculTaxiServiceImpl calculTaxiService;

    @Override
    @Transactional
    public MessageResponse save(VoitureRequest request, Long cinClient) {
        voitureRepository.findByMatricule(request.matricule()).ifPresent(v -> {
            throw new DuplicateResourceException("Cette voiture existe déjà !");
        });
        Client client = clientRepository.findByCin(cinClient)
            .orElseThrow(() -> new ResourceNotFoundException("Client introuvable — cin=" + cinClient));
        Voiture voiture = voitureMapper.toEntity(request);
        voiture.setClient(client);
        voitureRepository.save(voiture);
        log.info("Voiture ajoutée — matricule={}", request.matricule());
        return new MessageResponse(true, "Succès", "Voiture ajoutée avec succès.");
    }

    @Override
    @Transactional
    public MessageResponse update(VoitureRequest request, Long idVoiture, Long cinClient) {
        voitureRepository.findById(idVoiture)
            .orElseThrow(() -> new ResourceNotFoundException("Voiture introuvable — id=" + idVoiture));
        Client client = clientRepository.findByCin(cinClient)
            .orElseThrow(() -> new ResourceNotFoundException("Client introuvable — cin=" + cinClient));
        Voiture voiture = voitureMapper.toEntity(request);
        voiture.setId(idVoiture);
        voiture.setClient(client);
        voitureRepository.save(voiture);
        log.info("Voiture mise à jour — id={}", idVoiture);
        return SUCCESS;
    }

    @Override
    @Transactional
    public MessageResponse delete(Long id) {
        Voiture voiture = voitureRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Voiture introuvable — id=" + id));
        voitureRepository.delete(voiture);
        log.info("Voiture supprimée — id={}", id);
        return new MessageResponse(true, "Succès", "L'enregistrement a été supprimé avec succès.");
    }

    @Override
    @Transactional(readOnly = true)
    public List<VoitureResponse> findAll() {
        return voitureRepository.findAll().stream()
            .map(voitureMapper::toDto)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VoitureResponse findById(Long id) {
        return voitureRepository.findById(id)
            .map(voitureMapper::toDto)
            .orElseThrow(() -> new ResourceNotFoundException("Voiture introuvable — id=" + id));
    }

    @Override
    @Transactional(readOnly = true)
    public double calculPrime(String matricule) {
        Voiture voiture = voitureRepository.findByMatricule(matricule)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Voiture introuvable — matricule=" + matricule));
        Client client = voiture.getClient();
        return switch (voiture.getType()) {
            case privee     -> calculService.calculApayer(
                voiture.getCv(), voiture.getMf(), voiture.getPrix(),
                client.getClasse(), voiture.getNbplace(), voiture.getBgl(), voiture.getAssist());
            case commerciale -> calculComService.calculApayer(
                voiture.getCv(), voiture.getMf(), voiture.getPrix(),
                client.getClasse(), voiture.getNbplace(), voiture.getBgl(), voiture.getAssist());
            case taxi        -> calculTaxiService.calculApayer(
                voiture.getMf(), voiture.getPrix(),
                client.getClasse(), voiture.getNbplace(), voiture.getBgl(), voiture.getAssist());
        };
    }
}
