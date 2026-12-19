package com.dirhamflow.manager;

import com.dirhamflow.adapters.RailAdapter;
import com.dirhamflow.model.SettlementRecord;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReconciliationManager {
    private static final BigDecimal TOLERANCE_AED = new BigDecimal("1.00");

    private final RailAdapter payInAdapter;
    private final RailAdapter payoutAdapter;

    public ReconciliationManager(RailAdapter payInAdapter, RailAdapter payoutAdapter) {
        this.payInAdapter = payInAdapter;
        this.payoutAdapter = payoutAdapter;
    }

    public Map<String, SettlementRecord.Status> reconcile(List<SettlementRecord> ledgerRecords, String window) {
        Map<String, SettlementRecord> payIns = indexById(payInAdapter.fetchStatement(window));
        Map<String, SettlementRecord> payouts = indexById(payoutAdapter.fetchStatement(window));
        Map<String, SettlementRecord.Status> results = new LinkedHashMap<>();

        for (SettlementRecord ledger : ledgerRecords) {
            String id = ledger.getE2eId();
            SettlementRecord payIn = payIns.get(id);
            SettlementRecord payout = payouts.get(id);

            if (payout != null && payout.getStatus() == SettlementRecord.Status.REVERSED_PAYOUT) {
                results.put(id, SettlementRecord.Status.REVERSED_PAYOUT);
                continue;
            }
            if (payIn == null || payout == null) {
                results.put(id, SettlementRecord.Status.BREAK_EXCEPTION);
                continue;
            }

            BigDecimal diff = payIn.getAmountAED().subtract(payout.getAmountAED()).abs();
            if (diff.compareTo(TOLERANCE_AED) <= 0) {
                results.put(id, SettlementRecord.Status.RECONCILED);
            } else {
                results.put(id, SettlementRecord.Status.BREAK_EXCEPTION);
            }
        }

        for (String payInId : payIns.keySet()) {
            results.putIfAbsent(payInId, SettlementRecord.Status.UNMATCHED_PAYIN);
        }

        return results;
    }

    private Map<String, SettlementRecord> indexById(List<SettlementRecord> records) {
        Map<String, SettlementRecord> map = new LinkedHashMap<>();
        for (SettlementRecord r : records) {
            map.put(r.getE2eId(), r);
        }
        return map;
    }
}
