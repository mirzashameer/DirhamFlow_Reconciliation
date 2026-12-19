package com.dirhamflow.adapters;

import com.dirhamflow.model.SettlementRecord;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class UAEFTSAdapter implements RailAdapter {
    @Override
    public String getRailName() {
        return "UAEFTS_HIGH_VALUE";
    }

    @Override
    public List<SettlementRecord> fetchStatement(String window) {
        return List.of(
            new SettlementRecord("E2E-2001", new BigDecimal("15000.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-2002", new BigDecimal("15002.50"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN)
        );
    }
}
