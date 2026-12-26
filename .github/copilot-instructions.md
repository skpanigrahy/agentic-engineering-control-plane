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
