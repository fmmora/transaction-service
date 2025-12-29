package org.acme.transaction.resource.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.transaction.resource.dto.TransferRequest;
import org.acme.transaction.resource.service.TransactionService;

@Path("/transfer")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TransactionResource {

    @Inject
    TransactionService service;

    @POST
    public Response transfer(TransferRequest request) {
        service.transfer(request);
        return Response.ok().build();
    }
}
