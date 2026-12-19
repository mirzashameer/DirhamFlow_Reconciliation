package com.dirhamflow;

import com.dirhamflow.adapters.AaniAdapter;
import com.dirhamflow.adapters.IndiaNostroAdapter;
import com.dirhamflow.manager.ReconciliationManager;
import com.dirhamflow.model.SettlementRecord;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ReconciliationManagerTest {
    @Test
    void reconcilesExactMatchToleranceReversalAndUnmatched() {
        List<SettlementRecord> ledger = List.of(
            new SettlementRecord("E2E-1001", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1002", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1003", new BigDecimal("2400.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN)
        );

        ReconciliationManager manager = new ReconciliationManager(new AaniAdapter(), new IndiaNostroAdapter());
        Map<String, SettlementRecord.Status> outcomes = manager.reconcile(ledger, "2H_INTRADAY");

        assertEquals(SettlementRecord.Status.RECONCILED, outcomes.get("E2E-1001"));
        assertEquals(SettlementRecord.Status.RECONCILED, outcomes.get("E2E-1002"));
        assertEquals(SettlementRecord.Status.REVERSED_PAYOUT, outcomes.get("E2E-1003"));
        assertEquals(SettlementRecord.Status.UNMATCHED_PAYIN, outcomes.get("E2E-9999"));
    }
}
