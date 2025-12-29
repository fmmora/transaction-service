package org.acme.transaction.resource.client;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.math.BigDecimal;

@ApplicationScoped
public class AccountClient {

    private static final String BASE_URL = "http://localhost:8082/accounts";

    private final Client client = ClientBuilder.newClient();

    public void debit(String accountNumber, BigDecimal amount) {
        Response response =client.target(BASE_URL)
                .path(accountNumber)
                .path("debit")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(amount));

        if (response.getStatus() >= 400) {
            throw new IllegalStateException("Debit failed: HTTP " + response.getStatus());
        }
    }

    public void credit(String accountNumber, BigDecimal amount) {
        Response response = client.target(BASE_URL)
                .path(accountNumber)
                .path("credit")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.json(amount));

        if (response.getStatus() >= 400) {
            throw new IllegalStateException("Credit failed: HTTP " + response.getStatus());
        }
    }
}
