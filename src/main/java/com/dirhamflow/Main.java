package com.dirhamflow;

import com.dirhamflow.adapters.AaniAdapter;
import com.dirhamflow.adapters.IndiaNostroAdapter;
import com.dirhamflow.manager.ReconciliationManager;
import com.dirhamflow.model.SettlementRecord;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<SettlementRecord> ledger = List.of(
            new SettlementRecord("E2E-1001", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1002", new BigDecimal("1800.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN),
            new SettlementRecord("E2E-1003", new BigDecimal("2400.00"), new BigDecimal("22.85"), Instant.now(), SettlementRecord.Status.OPEN)
        );

        ReconciliationManager manager = new ReconciliationManager(
            new AaniAdapter(),
            new IndiaNostroAdapter()
        );

        var outcomes = manager.reconcile(ledger, "2H_INTRADAY");
        outcomes.forEach((id, status) -> System.out.println(id + " -> " + status));
    }
}
