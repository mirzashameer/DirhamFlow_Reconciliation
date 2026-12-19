package com.dirhamflow.adapters;

import com.dirhamflow.model.SettlementRecord;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class AaniAdapter implements RailAdapter {
    @Override
    public String getRailName() {
        return "AANI_UAE";
    }

    @Override
    public List<SettlementRecord> fetchStatement(String window) {
        return List.of(
            new SettlementRecord("E2E-1001", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1002", new BigDecimal("1800.75"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-9999", new BigDecimal("500.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN)
        );
    }
}
