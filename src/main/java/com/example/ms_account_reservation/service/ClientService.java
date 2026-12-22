package com.example.ms_account_reservation.service;

import com.example.ms_account_reservation.api.model.ClientCreateRequest;
import com.example.ms_account_reservation.api.model.ClientResponse;
import com.example.ms_account_reservation.api.model.ClientResponseExists;
import com.example.ms_account_reservation.entity.Client;
import com.example.ms_account_reservation.entity.ClientStatus;
import com.example.ms_account_reservation.mapper.ClientMapper;
import com.example.ms_account_reservation.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {

    private final ClientMapper clientMapper;
    private final ClientRepository clientRepository;

    public ClientService(ClientMapper clientMapper, ClientRepository clientRepository) {
        this.clientMapper = clientMapper;
        this.clientRepository = clientRepository;
    }

    public ClientResponse createClient(ClientCreateRequest request) {
        Client client = clientMapper.toClient(request);
        clientRepository.save(client);
        return clientMapper.toClientResponse(client);
    }

    public ClientResponse getClient(UUID id) {
        Client client = clientRepository.findById(id).orElseThrow();
        return clientMapper.toClientResponse(client);
    }

    public ClientResponseExists getClientExists(UUID id) {
        Optional<Client> found = clientRepository.findById(id);
        if (found.isEmpty()) {
            ClientResponseExists response = new ClientResponseExists();
            return response.exists(false);
        } else {
            Client client = found.orElseThrow();
            return clientMapper.toClientExists(client);
        }
    }

    public ClientResponse updateClient(ClientCreateRequest request, UUID id) {
        Client client = clientRepository.findById(id).orElseThrow();
        clientMapper.updateClient(request, client);
        Client updated = clientRepository.save(client);
        return clientMapper.toClientResponse(updated);
    }

    public void deleteClient(UUID id) {
        Client client = clientRepository.findById(id).orElseThrow();
        client.setStatus(ClientStatus.DELETED);
        clientRepository.save(client);
    }
}
