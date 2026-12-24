package com.example.ms_account_reservation.controller;

import com.example.ms_account_reservation.api.ClientsApi;
import com.example.ms_account_reservation.api.model.ClientCreateRequest;
import com.example.ms_account_reservation.api.model.ClientPage;
import com.example.ms_account_reservation.api.model.ClientResponse;
import com.example.ms_account_reservation.api.model.ClientResponseExists;
import com.example.ms_account_reservation.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ClientController implements ClientsApi {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @Override
    public ResponseEntity<ClientResponse> createClient(ClientCreateRequest clientCreateRequest) {
        ClientResponse response = clientService.createClient(clientCreateRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<Void> deleteClient(UUID clientId) {
        clientService.deleteClient(clientId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<ClientResponse> getClient(UUID clientId) {
        ClientResponse response = clientService.getClient(clientId);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ClientResponseExists> getClientExists(UUID clientId) {
        ClientResponseExists response = clientService.getClientExists(clientId);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ClientPage> getClients(Integer page, Integer size, String fullName, Long mdmCode) {
        ClientPage response = clientService.getClients(page, size, fullName, mdmCode);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ClientResponse> updateClient(UUID clientId, ClientCreateRequest clientCreateRequest) {
        ClientResponse response = clientService.updateClient(clientCreateRequest, clientId);
        return ResponseEntity.ok(response);
    }
}
