# DirhamFlow: Cross-Border Settlement Reconciliation System

A FinTech & Payments Business Analysis case study and Java implementation resolving **three-way settlement reconciliation breaks** across the **UAE -> India** remittance corridor.

## 1. Business Context & Problem Statement
- **Company:** DirhamFlow (fictional), a CBUAE-licensed digital remittance platform processing **15,000+ daily AED-to-INR transfers** (avg. ticket AED 1,800).
- **Problem:** Reconciliation breaks across the internal ledger, UAE rails (Aani / UAEFTS), and India partner Nostro reports (IMPS / UPI).
- **Impact:** 3.4% (~510/day) manual exceptions, AED 420,000+ daily trapped liquidity, and SLA breach risk.

## 2. Core Use Case & Exception Routing
- **Cadence:** 2-hour intraday (`2H_INTRADAY`) and EOD batches matched by ISO 20022 `E2E_ID`.
- **Tolerance:** Variance `<= AED 1.00` -> `RECONCILED` (micro-variance to `FX_VARIANCE_GL`).
- **Exceptions:** Silent reversal -> `REVERSED_PAYOUT`; orphan pay-in -> `UNMATCHED_PAYIN`; missing leg or `> AED 1.00` -> `BREAK_EXCEPTION` (Maker-Checker).

## 3. Architecture (Bridge Pattern)
`ReconciliationManager` bridges to `RailAdapter` implementations (`AaniAdapter`, `IndiaNostroAdapter`) so new corridors plug in without changing matching logic.

## 4. Risk Management Matrix
| ID | Risk | Likelihood | Impact | Mitigation |
| :--- | :--- | :--- | :--- | :--- |
| R-01 | Suspense liquidity breach | High | High | 2h batch + 15-min alert SLA |
| R-02 | Duplicate refund | Medium | Critical | Idempotency + Maker-Checker |
| R-03 | FX/VAT rounding drift | High | Medium | `+- AED 1.00` cap to GL |
| R-04 | Audit lineage gap | Low | Critical | Append-only audit log |

## 5. Run Locally
```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out com.dirhamflow.Main
```
