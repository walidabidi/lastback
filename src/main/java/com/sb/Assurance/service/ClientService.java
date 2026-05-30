package com.sb.Assurance.service;

import com.sb.Assurance.dto.ClientRequest;
import com.sb.Assurance.dto.ClientResponse;
import com.sb.Assurance.dto.MessageResponse;

import java.util.List;

public interface ClientService {
    MessageResponse save(ClientRequest request, Long agenceId);
    MessageResponse update(Long id, Long agenceId, ClientRequest request);
    MessageResponse bloquer(Long id);
    MessageResponse debloquer(Long id);
    List<ClientResponse> findAllActive();
    List<ClientResponse> findAllBlocked();
    ClientResponse findById(Long id);
    ClientResponse findByCin(Long cin);
}
