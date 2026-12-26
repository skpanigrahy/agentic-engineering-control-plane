# ADR-004: Mandatory execution gateway

- Status: Accepted

## Decision
Every agent execution and tool invocation passes through a backend Execution Gateway that performs authorization, policy, approval, validation, idempotency and audit checks.

## Consequences
Adapters cannot be invoked directly by controllers or frontend code. Side effects require evidence and safe retry semantics.
