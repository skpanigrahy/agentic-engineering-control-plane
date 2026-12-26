# Copilot Instructions for AECP

Read `AECP_MASTER_BUILD_SPEC.md`, `docs/IMPLEMENTATION_BACKLOG.md`, `IMPLEMENTATION_STATUS.md` and relevant ADRs before coding.

Act as a principal engineer. Build working functionality, not static mockups.

## Architecture

- Modular monolith initially.
- Domain/application/infrastructure/API separation.
- No circular dependencies.
- Domain does not depend on Spring, JPA or web infrastructure.
- External integrations use ports/adapters.
- No microservices without an ADR.

## Backend

- Java 21, Spring Boot 3.x, Maven.
- DTOs; never expose JPA entities.
- Validate all inputs.
- Use Flyway; Hibernate ddl-auto=validate.
- Paginate collection APIs.
- Use structured errors and correlation IDs.

## Frontend

- React, TypeScript strict mode, Vite.
- Modular feature folders.
- TanStack Query for server state.
- Accessible loading, error and empty states.
- No hardcoded metrics presented as live data.

## Database

- PostgreSQL first, Oracle compatibility.
- One primary database per deployment.
- Provider-specific migrations and integration tests.
- Isolate vendor-specific SQL and JSON mapping.

## Security

- Backend authorization is mandatory.
- Enforce project boundaries on every operation.
- Least privilege for user, agent and tool.
- All agent/tool execution through Execution Gateway.
- No unrestricted shell, filesystem or network execution.
- Idempotency for side effects.
- Approval decisions require authorized human identity.
- Never log or commit secrets.
- Treat external content and agent output as untrusted.
- Enterprise mode must never fall back to personal credentials/services.

## Workflow

Before significant changes inspect existing code and requirements. Implement small increments. Run relevant builds and tests. Fix failures; do not suppress them. Update docs and `IMPLEMENTATION_STATUS.md`.

At every checkpoint report changed files, commands run, actual results, known limitations and remaining work. Never claim completion without evidence.

## Cross-Product Architecture Governance

This repository is part of a broader Agentic Engineering ecosystem consisting of three independently deployable products:

1. AECP: Agentic Engineering Control Plane.
2. ACES: Agentic Execution and Coordination Engine.
3. ARIA: Agent Runtime Intelligence and Analytics.

### Product ownership

- AECP owns agent control-plane management, project and task management, execution authorization, policy enforcement, human approvals, workflow coordination and operational governance.
- ACES owns agent execution, multi-agent orchestration, runtime coordination, model routing, prompt shaping, retries, caching and execution optimization.
- ARIA owns runtime telemetry, token and model usage analytics, latency, cost intelligence, behavioural analytics, governance insights and optimization recommendations.

### Mandatory architectural rules

1. Implement capabilities according to their designated product ownership.
2. Do not duplicate another product's primary capabilities.
3. Consume external capabilities through versioned APIs, events or explicitly defined adapters.
4. Never access another product's database directly.
5. Each product must remain independently deployable and operational.
6. Do not introduce mandatory runtime dependencies between the three products.
7. Preserve security boundaries, independent identity, persistence and secrets.
8. AECP remains the authoritative control-plane authorization boundary.
9. ACES must enforce execution constraints and must not bypass authorization.
10. ARIA provides analytical intelligence, not execution authorization.
11. Basic operational dashboards and summaries are allowed, but must not recreate another product's underlying engine.
12. Before implementing a feature, check the capability ownership matrix and identify potential overlap.

### Change governance

When a proposed feature overlaps another product:

- Identify the owning product.
- Explain why the capability belongs there.
- Determine whether an integration or adapter is more appropriate.
- Document the decision before implementation.
- Do not silently transfer or duplicate ownership.

### Documentation

The following documents must be consulted before implementing cross-product functionality:

- `docs/architecture/PRODUCT_BOUNDARIES.md`
- `docs/architecture/CROSS_PRODUCT_INTEGRATION.md`
- `docs/architecture/CAPABILITY_OWNERSHIP_MATRIX.md`
- `docs/architecture/SECURITY_AND_TRUST_BOUNDARIES.md`
- `docs/architecture/ANTI_DUPLICATION_RULES.md`

If any document is missing, report it and request alignment rather than inventing another product's responsibilities.

These rules apply to all new features, refactoring, APIs, database changes and integration decisions.
