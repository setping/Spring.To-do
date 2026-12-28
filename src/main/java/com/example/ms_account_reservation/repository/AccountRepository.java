package com.example.ms_account_reservation.repository;

import com.example.ms_account_reservation.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {

    @Query("""
            select count(a) > 0 from Account a
            where
            a.clientId.id = :clientId
            and
            a.statusId.name not in ('CANCELLED', 'CLOSED')
            """)
    boolean hasActiveAccount(UUID clientId);
}