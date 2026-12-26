# ADR-002: PostgreSQL and Oracle portability

- Status: Accepted

## Decision
PostgreSQL is the initial development provider. Oracle is a supported provider through explicit configuration, provider-specific migrations and integration tests. A deployment selects exactly one primary database.

## Consequences
Additional migration and integration-test work is required. Vendor-specific SQL must be isolated.
