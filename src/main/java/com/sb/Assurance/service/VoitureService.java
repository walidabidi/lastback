package com.sb.Assurance.service;

import com.sb.Assurance.dto.MessageResponse;
import com.sb.Assurance.dto.VoitureRequest;
import com.sb.Assurance.dto.VoitureResponse;

import java.util.List;

public interface VoitureService {
    MessageResponse save(VoitureRequest request, Long cinClient);
    MessageResponse update(VoitureRequest request, Long idVoiture, Long cinClient);
    MessageResponse delete(Long id);
    List<VoitureResponse> findAll();
    VoitureResponse findById(Long id);
    double calculPrime(String matricule);
}
