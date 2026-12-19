package com.dirhamflow.model;

import java.math.BigDecimal;
import java.time.Instant;

public class SettlementRecord {
    public enum Status {
        OPEN,
        RECONCILED,
        UNMATCHED_PAYIN,
        REVERSED_PAYOUT,
        BREAK_EXCEPTION
    }

    private final String e2eId;
    private final BigDecimal amountAED;
    private final BigDecimal fxRate;
    private final Instant settledAt;
    private Status status;

    public SettlementRecord(String e2eId, BigDecimal amountAED, BigDecimal fxRate, Instant settledAt, Status status) {
        this.e2eId = e2eId;
        this.amountAED = amountAED;
        this.fxRate = fxRate;
        this.settledAt = settledAt;
        this.status = status;
    }

    public String getE2eId() { return e2eId; }
    public BigDecimal getAmountAED() { return amountAED; }
    public BigDecimal getFxRate() { return fxRate; }
    public Instant getSettledAt() { return settledAt; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}
