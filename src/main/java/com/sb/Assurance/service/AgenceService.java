package com.sb.Assurance.service;

import com.sb.Assurance.dto.AgenceRequest;
import com.sb.Assurance.dto.AgenceResponse;
import com.sb.Assurance.dto.MessageResponse;

import java.util.List;

public interface AgenceService {
    MessageResponse save(AgenceRequest request);
    MessageResponse update(Long id, AgenceRequest request);
    MessageResponse fermer(Long id);
    MessageResponse ouvrir(Long id);
    List<AgenceResponse> findAllOpen();
    List<AgenceResponse> findAllClosed();
    AgenceResponse findById(Long id);
}
