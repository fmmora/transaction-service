package org.acme.transaction.resource.dto;

import java.math.BigDecimal;

public class TransferRequest {

    public String fromAccount;
    public String toAccount;
    public BigDecimal amount;
}
