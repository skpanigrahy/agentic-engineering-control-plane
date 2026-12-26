# AECP Implementation Backlog

This backlog translates the approved master specification into milestone-level work. It does not represent implementation status.

## M0: Architecture and Repository Initialization

- Complete repository and architecture validation.
- Preserve modular monolith and ports-and-adapters boundaries.
- Confirm edition isolation and database portability decisions.
- Document gateway, approval, security and audit requirements.
- Reproduce Maven and frontend builds.

## M1: Foundation

- JDK 21 toolchain and Maven Wrapper validation.
- Maven Enforcer and module-boundary rules.
- Spring configuration validation by edition, environment and database provider.
- PostgreSQL baseline and Flyway setup.
- Security, JPA, validation and structured API foundations.
- Frontend routing, query state and accessible loading/error/empty patterns.
- Docker/Compose development startup.

## M2: Projects, Agents and Tasks

- Project, membership and project-owner APIs.
- Agent registry and capability metadata.
- Task lifecycle, dependencies and assignments.
- Server-side project authorization and isolation tests.

## M3: Visual Canvas

- React Flow project/task/agent/execution/approval/artefact nodes.
- Persisted canvas layouts and entity references.
- Accessible list/table alternative and filtering.

## M4: Execution Gateway

- Mandatory gateway request validation and authorization.
- Policy and approval evaluation.
- Idempotency and audit event persistence.
- Deterministically labelled mock execution adapter.
- Tool allowlist and execution limits.

## M5: Sessions, Events and Approvals

- Execution sessions and structured event persistence.
- SSE session event stream.
- Needs Me/approval centre.
- Immutable authorized approval decisions.

## M6: Workflows and Artefacts

- Versioned workflow definitions and sequential execution.
- Cancellation, retry and human checkpoints.
- Artefact metadata and object-storage abstraction.

## M7: Observability and Cost

- Execution, latency, retry, tool and approval metrics.
- OpenTelemetry and Prometheus integration.
- Cost values derived from persisted usage and pricing metadata.

## M8: Oracle Compatibility

- Oracle migrations and JSON/UUID mappings.
- Oracle integration test suite.
- Provider-specific transaction and pagination validation.

## M9: Personal Cloud

- Independent personal-cloud deployment configuration.
- Approved personal identity, secret and storage providers.
- Cloud deployment and backup procedures.

## M10: Enterprise Readiness

- Corporate identity and secret provider integration.
- Enterprise fail-closed startup validation.
- Dependency, license and security scanning.
- Corporate deployment manifests and software intake evidence.

## Cross-Product Alignment

Before any cross-product feature, integration or API work:

- Consult `docs/architecture/PRODUCT_BOUNDARIES.md`.
- Consult `docs/architecture/CROSS_PRODUCT_INTEGRATION.md`.
- Consult `docs/architecture/CAPABILITY_OWNERSHIP_MATRIX.md`.
- Consult `docs/architecture/SECURITY_AND_TRUST_BOUNDARIES.md`.
- Consult `docs/architecture/ANTI_DUPLICATION_RULES.md`.
- Identify the owning product and document integration versus duplication decisions.

These documents are currently missing and require alignment before cross-product implementation decisions are made.

## Acceptance Rule

A milestone is complete only when implementation, tests, authorization checks, documentation and acceptance evidence exist. Static mock screens do not constitute implemented functionality.
