package com.example.ms_account_reservation.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_id", nullable = false)
    private AccountStatus statusId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client clientId;

    @Column(name = "account_type", nullable = false)
    private String accountType;

    @Column(name = "currency_code", nullable = false)
    private String currencyCode;

    public Account(AccountStatus statusId, Client clientId, String accountType, String currencyCode) {
        this.statusId = statusId;
        this.clientId = clientId;
        this.accountType = accountType;
        this.currencyCode = currencyCode;
    }

    protected Account() {
    }

    public UUID getId() {
        return id;
    }

    public AccountStatus getStatusId() {
        return statusId;
    }

    public void setStatusId(AccountStatus statusId) {
        this.statusId = statusId;
    }

    public Client getClientId() {
        return clientId;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
