package com.example.ms_account_reservation.repository;

import com.example.ms_account_reservation.entity.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
    Optional<Client> findByMdmCode(Long mdmCode);

    @Query("""
            select c from Client c
            where
            (:fullName is null or lower(c.fullName) like lower(concat('%', cast(:fullName as String), '%')))
            and
            (:mdmCode is null or c.mdmCode = :mdmCode)
            """)
    Page<Client> filtered(String fullName, Long mdmCode, Pageable pageable);
}