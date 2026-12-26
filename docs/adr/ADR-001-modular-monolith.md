# ADR-001: Modular Monolith

- Status: Accepted

## Context
The initial product must be straightforward to develop, test and deploy locally and in controlled environments.

## Decision
Use a modular monolith with explicit module boundaries and ports-and-adapters design. Extract services only when justified by evidence and a new ADR.

## Consequences
Simpler deployment and local development; module boundaries must be enforced through tests and review.
