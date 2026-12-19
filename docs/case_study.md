# Business Requirements Summary: DirhamFlow Reconciliation

## Functional Requirements
- **FR-01 Correlation ID:** Enforce ISO 20022 E2E_ID across pay-in, ledger, FX lock, and Nostro payout.
- **FR-02 Tolerance Matching:** Auto-reconcile variances <= AED 1.00; post micro-differences to FX_VARIANCE_GL.
- **FR-03 Exception Routing:** Flag UNMATCHED_PAYIN (15-min SLA), REVERSED_PAYOUT (refund queue), and BREAK_EXCEPTION (Maker-Checker).

## Non-Functional Requirements
- **NFR-01 Auditability:** Append-only logs capturing maker, checker, timestamp, and reason code.
- **NFR-02 Extensibility:** Bridge Pattern allows Aani, UAEFTS, and future corridors without altering core matching.
