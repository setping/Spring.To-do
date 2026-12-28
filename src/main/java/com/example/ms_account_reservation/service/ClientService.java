package com.example.ms_account_reservation.service;

import com.example.ms_account_reservation.api.model.*;
import com.example.ms_account_reservation.entity.Client;
import com.example.ms_account_reservation.entity.ClientStatus;
import com.example.ms_account_reservation.exception.ClientHasActiveAccountException;
import com.example.ms_account_reservation.exception.ClientMdmCodeExistsException;
import com.example.ms_account_reservation.exception.ClientNotFoundException;
import com.example.ms_account_reservation.mapper.ClientMapper;
import com.example.ms_account_reservation.repository.AccountRepository;
import com.example.ms_account_reservation.repository.ClientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {

    private final ClientMapper clientMapper;
    private final ClientRepository clientRepository;
    private final AccountRepository accountRepository;

    public ClientService(ClientMapper clientMapper, ClientRepository clientRepository, AccountRepository accountRepository) {
        this.clientMapper = clientMapper;
        this.clientRepository = clientRepository;
        this.accountRepository = accountRepository;
    }

    public ClientResponse createClient(ClientCreateRequest request) {
        Optional<Client> found = clientRepository.findByMdmCode(request.getMdmCode());
        if (found.isPresent()) {
            throw new ClientMdmCodeExistsException();
        }
        Client client = clientMapper.toClient(request);
        clientRepository.save(client);
        return clientMapper.toClientResponse(client);
    }

    public ClientResponse getClient(UUID id) {
        Client client = clientRepository.findById(id).orElseThrow(() -> new ClientNotFoundException());
        return clientMapper.toClientResponse(client);
    }

    public ClientPage getClients(int page, int size, String fullName, Long mdmCode) {
        Page<Client> clientsPage = clientRepository.filtered(fullName, mdmCode, PageRequest.of(page, size, Sort.by("createdAt", "id")));
        List<Client> clients = clientsPage.getContent();
        List<ClientResponse> clientResponses = clientMapper.toClientResponse(clients);

        PageInfo pageInfo = new PageInfo();
        pageInfo.pageNumber(clientsPage.getNumber());
        pageInfo.pageSize(clientsPage.getSize());
        pageInfo.totalPages(clientsPage.getTotalPages());
        pageInfo.totalElements(clientsPage.getTotalElements());

        ClientPage clientPage = new ClientPage();
        clientPage.content(clientResponses);
        clientPage.pageable(pageInfo);
        return clientPage;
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
        Client client = clientRepository.findById(id).orElseThrow(() -> new ClientNotFoundException());
        clientMapper.updateClient(request, client);
        Client updated = clientRepository.save(client);
        return clientMapper.toClientResponse(updated);
    }

    public void deleteClient(UUID id) {
        Client client = clientRepository.findById(id).orElseThrow(() -> new ClientNotFoundException());
        if (accountRepository.hasActiveAccount(id)) {
            throw new ClientHasActiveAccountException();
        }
        client.setStatus(ClientStatus.DELETED);
        clientRepository.save(client);
    }
}
