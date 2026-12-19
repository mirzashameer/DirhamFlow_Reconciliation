package com.dirhamflow.adapters;

import com.dirhamflow.model.SettlementRecord;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class IndiaNostroAdapter implements RailAdapter {
    @Override
    public String getRailName() {
        return "INDIA_NOSTRO_IMPS";
    }

    @Override
    public List<SettlementRecord> fetchStatement(String window) {
        return List.of(
            new SettlementRecord("E2E-1001", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1002", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1003", new BigDecimal("2400.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.REVERSED_PAYOUT)
        );
    }
}
