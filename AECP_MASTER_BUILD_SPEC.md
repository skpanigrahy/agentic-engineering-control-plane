# AECP Master Build Specification
Version 1.0 | Status: Approved architecture baseline

## 1. Mission
Build a secure, extensible Agentic Engineering Control Plane that lets individuals and engineering teams organize projects, register agents, assign tasks, visualize workflows, observe executions, review artefacts and govern consequential actions.

AECP is the management, visibility, governance and human-interaction layer above agent execution frameworks. It is not intended to replace LangGraph, CrewAI or other execution frameworks.

## 2. Product editions and deployment targets
One shared source codebase must support:
1. PERSONAL / LOCAL
2. PERSONAL / CLOUD
3. ENTERPRISE / CORPORATE

Branding, enabled integrations, identity provider, database provider, object storage and model providers are configurable. Do not create duplicated personal and enterprise source trees.

Every deployment is independent. Never share databases, credentials, secrets, projects, agent sessions, artefacts, memory or audit records between personal and enterprise instances. Do not implement automatic synchronization between editions.

Corporate use is subject to employer approval, security review, software intake, dependency review and deployment policies. Never move corporate code/data into personal accounts or services.

## 3. Architecture principles
- Modular monolith initially; no microservices unless an ADR justifies extraction.
- Hexagonal/ports-and-adapters boundaries inside backend modules.
- API-first contracts.
- Backend-enforced authorization.
- Least privilege for users, agents and tools.
- All tool execution passes through the Execution Gateway.
- Human approval for configured consequential actions.
- Idempotency for side-effecting operations.
- Independent verification/evidence for important outcomes.
- Project-scoped context and memory.
- Reproducible builds and versioned releases.
- Database portability tested, not assumed.

## 4. Technology baseline
Frontend: React, TypeScript strict mode, Vite, React Router, TanStack Query, Zustand where appropriate, React Flow, accessible component system.
Backend: Java 21, Spring Boot 3.x compatible release, Maven, Spring Security, Spring Data JPA, Bean Validation, OpenAPI.
Database: PostgreSQL initial development provider; Oracle compatibility through explicit profiles, migrations and integration tests.
Events: application event abstraction and SSE initially. Kafka is optional future infrastructure.
Observability: OpenTelemetry and Prometheus integration.
Deployment: Docker and Docker Compose initially; cloud/corporate deployment manifests later.
Storage: object-storage abstraction; local filesystem adapter for development only.

Pin compatible dependency versions. Use Maven Wrapper and Node lockfile. Do not use Hibernate schema auto-update in production; use Flyway migrations and schema validation.

## 5. Core modules
1. Identity and access management.
2. Projects and project membership.
3. Agent registry and capability metadata.
4. Tasks and dependencies.
5. Workflow definitions and executions.
6. Visual canvas and saved layouts.
7. Execution Gateway and agent adapters.
8. Agent sessions and events.
9. Needs Me / human approval centre.
10. Artefact metadata, storage and versioning.
11. Audit and governance.
12. Observability and cost intelligence.
13. Notifications and settings.

## 6. User roles
Administrator, Project Owner, Engineering Lead, Engineer, Reviewer, Viewer. Role names do not automatically grant tool permissions. Permissions are explicit and checked server-side.

## 7. Project management
Users can create, edit, archive, search and filter projects; assign owners and members; define objectives, priority, status and milestones. All project access is checked on every relevant API operation.

## 8. Agent registry
Agent record includes ID, name, description, framework, provider/model identifier, version, capabilities, declared tools, owner, lifecycle status and configuration reference. Secret values must never be stored in ordinary agent configuration or returned by APIs.

Initial agent role examples: Architect, Research, Developer, Code Review, Security, Testing, Documentation, Data Analysis, Project Manager and Coordinator. These are labels, not implicit permissions.

## 9. Task management
Support task creation, assignment to a human or agent, priority, due date, parent-child relationships, dependencies, comments, attachments and status lifecycle:
BACKLOG, READY, ASSIGNED, RUNNING, WAITING, BLOCKED, IN_REVIEW, COMPLETED, FAILED, CANCELLED.
Validate state transitions in the backend.

## 10. Visual canvas
Use React Flow. Node types: project, task, agent, execution, approval, artefact and external tool. Edges represent dependencies or execution relationships. Persist layouts and references to real backend entities. Canvas must not be a static illustration. Provide accessible list/table alternatives and filters.

## 11. Execution Gateway
All agent execution and tool invocation must pass through a backend gateway. Before invocation:
- Authenticate requester and resolve effective identity.
- Authorize project, task, agent and tool access.
- Evaluate policy and approval requirements.
- Validate arguments and apply limits.
- Enforce idempotency for side effects.
- Record session and audit events.
- Execute through an adapter.
- Persist result and verification evidence.

Do not implement unrestricted shell execution, arbitrary filesystem access or unrestricted network access. Treat agent output, tool output and retrieved documents as untrusted data. Never let retrieved content override system policy.

## 12. Adapter contracts
Define interfaces for AgentExecutionAdapter, ModelProviderAdapter, ToolExecutionAdapter, KnowledgeProviderAdapter, IdentityProviderAdapter, EventPublisher and ArtefactStorageProvider.
Initial adapters: mock execution adapter; generic REST adapter later; LangGraph, CrewAI and MCP adapters only when their runtime and security requirements are defined. Framework-specific code must not leak into domain modules.
MCP servers and tools must be explicitly registered, allowlisted and authorized.

## 13. Sessions and events
Every execution has a session ID, project/task/agent references, framework/provider/model metadata, timestamps, status, duration, retry count, token usage where available, cost estimate where pricing data is available, error summary and output references.
Persist structured events such as queued, started, tool requested, tool completed, approval requested, approval decided, output produced, completed, failed and cancelled.
Avoid logging secrets or unnecessary sensitive prompt content.

## 14. Workflow engine
Support versioned definitions, sequential execution first, then parallel execution, conditional branching, retry policies, timeouts, cancellation, human checkpoints and resumability where the adapter supports it. Do not claim universal resumability across frameworks.

## 15. Human interaction centre
Consolidate agent questions, approvals, blocked tasks, failures and review requests. Support approve, reject, request changes, provide instructions, reassign and defer. Only authorized human identities may approve. Agents cannot approve their own privileged actions. Decisions are immutable audit events; corrections are additional events.

## 16. Artefacts
Store artefact metadata in the database and file bytes in an object-storage provider. Support Markdown, text, JSON, source bundles and common document formats as appropriate. Record provenance: project, task, session, creator, version, timestamp and storage reference. Enforce authorization on preview/download. Do not store large binaries in database rows.

## 17. Governance and security
Implement authentication, RBAC, project-level authorization, agent/tool permissions, policy evaluation, approval policies, audit events, rate limits, input validation, secret-provider interfaces and secure defaults. Frontend visibility is not a security boundary.
Audit records should capture actor, action, target, decision, timestamp, correlation/session ID and outcome without leaking credentials.
Enterprise identity and secret integrations must use approved corporate providers. No personal credentials in enterprise mode.

## 18. Observability
Capture executions, success/failure rates, duration, queue time, retries, tool invocations, approval wait time, token usage and estimated cost. Cost calculations must identify pricing source/version and avoid false precision. Metrics are derived from persisted events/records, not hardcoded dashboard values.

## 19. Database portability
Use JPA for common persistence and portable JPQL where practical. Isolate vendor-specific SQL and migration scripts. PostgreSQL JSONB and Oracle JSON/CLOB handling are not interchangeable. Use provider-specific migrations and integration tests. Do not run PostgreSQL and Oracle as simultaneous primary databases for one deployment. Select one provider at startup.
Use Flyway and `ddl-auto=validate`. Test pagination, UUID mapping, JSON mapping, transactions, constraints and concurrency against both engines.

## 20. Portable source and release
A source release must include Maven Wrapper, Node lockfile, Dockerfiles, Compose files, migrations, configuration templates, scripts, docs, dependency/license inventory and SBOM where tooling permits. No machine-specific absolute paths, personal credentials or runtime dependency on personal cloud resources.
Maintain VERSION and release manifest with app version, schema version, Java/Node requirements, dependency versions and deployment notes. Support approved dependency mirrors and offline builds where corporate policy requires.

## 21. Configuration
Use configuration profiles for edition and environment:
- AECP_EDITION=personal|enterprise
- AECP_ENVIRONMENT=local|cloud|corporate
- AECP_DATABASE=postgres|oracle

These are illustrative non-secret selectors. Secrets must come from environment injection or approved secret stores. Validate mandatory configuration at startup. Enterprise mode must fail closed if required enterprise settings are missing; never fall back to personal services.

## 22. APIs
REST APIs under /api/v1. Use DTOs, validation, pagination, consistent error formats, OpenAPI and correlation IDs. Do not expose persistence entities directly.

## 23. Testing
Unit, service, repository, API integration, authorization, project-isolation, idempotency, retry/cancellation, adapter contract, frontend, E2E and database-provider tests. Required end-to-end scenario: create project, register mock agent, create/assign task, execute, stream events, persist session, generate artefact, request approval, approve as authorized user, complete workflow and show real metrics.

## 24. Definition of done
A feature is done only when implementation, tests, authorization checks, documentation and acceptance evidence exist. Static mock screens do not count as implemented functionality. Simulated adapters must be visibly labelled.

## 25. Delivery approach
M0 architecture/repository; M1 foundation; M2 projects/agents/tasks; M3 canvas; M4 execution gateway/mock adapter; M5 sessions/events/approvals; M6 workflows/artefacts; M7 observability; M8 Oracle compatibility; M9 personal cloud; M10 enterprise readiness and approved corporate deployment.

At each milestone update IMPLEMENTATION_STATUS.md with files changed, commands run, actual test results, limitations and next tasks.
