package org.acme.transaction.resource.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.transaction.resource.client.AccountClient;
import org.acme.transaction.resource.dto.TransferRequest;

import java.math.BigDecimal;

@ApplicationScoped
public class TransactionService {

    @Inject
    AccountClient accountClient;

    public void transfer(TransferRequest request) {
        if (request.fromAccount.equals(request.toAccount)) {
            throw new IllegalArgumentException("Accounts must be different");
        }

        if (request.amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }

        accountClient.debit(request.fromAccount, request.amount);
        accountClient.credit(request.toAccount, request.amount);
    }
}

