package com.example.ms_account_reservation.mapper;

import com.example.ms_account_reservation.api.model.ClientCreateRequest;
import com.example.ms_account_reservation.api.model.ClientResponse;
import com.example.ms_account_reservation.api.model.ClientResponseExists;
import com.example.ms_account_reservation.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "status", ignore = true)
    Client toClient(ClientCreateRequest clientCreateRequest);

    ClientResponse toClientResponse(Client client);

    @Mapping(target = "exists", constant = "true")
    ClientResponseExists  toClientExists(Client client);
}
