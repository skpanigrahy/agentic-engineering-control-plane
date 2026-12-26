# Cross-Product Architecture Alignment: AECP, ACES and ARIA

We are developing three related but independently deployable engineering platforms:

1. AECP: Agentic Engineering Control Plane
2. ACES: Agentic Execution and Coordination Engine
3. ARIA: Agent Runtime Intelligence and Analytics

The purpose of this exercise is to establish clear architectural ownership, responsibility boundaries, integration contracts and anti-duplication rules across all three projects.

This is an architectural alignment exercise, not a request to merge the products or combine their codebases.

## 1. Understand the three product responsibilities

### AECP: Control Plane

AECP owns the management and control of agent engineering operations.

Its primary responsibilities include:

- Agent and agent-adapter registration and lifecycle management.
- Project, workspace and task management.
- Agent permissions and access management.
- Execution authorization and policy enforcement.
- Human approval and intervention workflows.
- Workflow definition and operational coordination.
- Agent sessions and execution visibility.
- Artefact and deliverable management.
- Operational audit records.
- Integration with execution engines and intelligence platforms.

AECP determines whether an execution request is authorized and under what conditions it may proceed.

AECP must retain its own Execution Gateway and security enforcement boundary.

It must not delegate authorization responsibility to an execution engine or analytics platform.

### ACES: Execution Engine

ACES owns agent execution and runtime orchestration.

Its primary responsibilities include:

- Agent execution lifecycle.
- Multi-agent orchestration.
- Agent coordination.
- Workflow execution runtime.
- Model routing and selection.
- Prompt shaping and runtime context management.
- Runtime caching.
- Retry and timeout control.
- Execution scheduling and optimization.
- Runtime resource management.
- Execution result and event production.

ACES receives authorized execution requests through defined interfaces.

It must not independently recreate AECP's project-management, identity-management, human-approval or control-plane capabilities.

ACES may enforce additional runtime safety constraints, but it must not bypass AECP authorization decisions.

### ARIA: Intelligence and Analytics Plane

ARIA owns runtime intelligence, telemetry analytics and governance intelligence.

Its primary responsibilities include:

- Model usage tracking.
- Token consumption tracking.
- Latency and retry analytics.
- Tool invocation analytics.
- Cost per request, agent, workflow and project.
- Runtime performance analysis.
- Agent behavioural analytics.
- Governance metrics and compliance insights.
- Runtime anomaly detection.
- Cost and efficiency optimisation insights.
- Reporting and analytical dashboards.

ARIA consumes runtime events, metrics and execution evidence from ACES and other supported sources.

It may provide recommendations and analytical signals to AECP and ACES.

It must not become the execution authorization engine or the agent orchestration platform.

## 2. Establish explicit ownership boundaries

Create an ownership matrix covering:

- Agent registry.
- Agent identity.
- Project and workspace management.
- Task management.
- Workflow definitions.
- Workflow execution.
- Agent runtime.
- Model routing.
- Tool authorization.
- Human approval.
- Execution policies.
- Runtime telemetry.
- Token accounting.
- Cost intelligence.
- Audit records.
- Compliance analytics.
- Execution history.
- Session management.
- Artefact management.
- Dashboards and reporting.

For each capability, identify:

1. Primary owning product.
2. Supporting products.
3. Data ownership.
4. API or event integration.
5. Capabilities that must not be duplicated.

Do not assign ownership based merely on existing implementation. Use the intended product architecture and identify deviations separately.

## 3. Define the integration architecture

Establish standard integration contracts.

AECP to ACES:

- Authorized execution requests.
- Agent and workflow references.
- Approved tool permissions.
- Execution constraints.
- Correlation and idempotency identifiers.
- Approval evidence references.
- Cancellation requests.
- Execution status and results.

ACES to AECP:

- Execution lifecycle events.
- Execution outcomes.
- Session references.
- Failure information.
- Result and artefact references.
- Verification evidence.

ACES to ARIA:

- Model invocation events.
- Token usage.
- Latency.
- Retry information.
- Tool invocation events.
- Runtime costs.
- Agent and workflow references.
- Execution outcomes.

ARIA to AECP and ACES:

- Cost intelligence.
- Performance insights.
- Anomaly signals.
- Governance analytics.
- Optimization recommendations.

Define versioned API/event contracts and avoid direct database coupling.

## 4. Security and trust boundaries

Preserve these principles:

- Each product remains independently deployable.
- Each product owns its own database and persistence model.
- No product directly reads or writes another product's database.
- Integrations use authenticated and authorized APIs or event contracts.
- Sensitive data must not be unnecessarily copied between products.
- Correlation identifiers should support traceability without exposing sensitive information.
- AECP remains the authoritative control-plane authorization boundary.
- ACES must not execute unauthorized requests.
- ARIA must not modify execution state simply because it has analytical access.
- Enterprise deployments must use independently approved infrastructure and integrations.

## 5. Anti-duplication rules

Do not implement a capability in another product merely because it is technically possible.

Examples:

- Do not build a second full agent orchestration engine inside AECP if ACES provides that capability through an adapter.
- Do not build a complete token and cost analytics engine inside AECP if ARIA provides it.
- Do not introduce project-management and approval workflows into ACES.
- Do not implement tool execution authorization inside ARIA.
- Do not make ARIA a mandatory runtime dependency for ACES.
- Do not make ACES a mandatory dependency for AECP.
- Do not make AECP dependent on ARIA to enforce security.

Basic operational visibility, execution history, cost summaries and health indicators may exist in AECP. These must consume information from the relevant owning system rather than recreate its analytical engine.

## 6. Independent operation and extensibility

All three products must remain useful independently.

AECP should support multiple execution adapters, including a deterministic mock adapter and future integrations with ACES, LangGraph, CrewAI and MCP-compatible runtimes.

ACES should be capable of operating with its own approved integrations and should not require AECP for every possible deployment.

ARIA should accept telemetry from multiple execution engines and providers, not exclusively ACES.

Avoid hard-coded product dependencies.

## 7. Repository documentation required

Inspect the existing repository and create or update the following documents without deleting or silently replacing established project decisions:

- `docs/architecture/PRODUCT_BOUNDARIES.md`
- `docs/architecture/CROSS_PRODUCT_INTEGRATION.md`
- `docs/architecture/CAPABILITY_OWNERSHIP_MATRIX.md`
- `docs/architecture/SECURITY_AND_TRUST_BOUNDARIES.md`
- `docs/architecture/ANTI_DUPLICATION_RULES.md`

Add an ADR documenting the product separation and integration principles.

Update the README with a concise description of this product's role in the broader ecosystem.

Update Copilot instructions so future implementation work respects these boundaries.

## 8. Review existing implementation and identify overlap

Inspect the current source code, APIs, database entities, documentation, backlog and planned features.

Identify:

- Existing duplicate capabilities.
- Potential future duplication.
- Incorrect ownership.
- Tight coupling.
- Missing integration contracts.
- Security boundary conflicts.
- Existing capabilities that should remain local to the product.

Do not automatically refactor or delete existing code.

Produce recommendations and explain the impact before proposing implementation changes.

## 9. Deliverables

Produce:

1. Product responsibility statement.
2. Capability ownership matrix.
3. Cross-product architecture diagram.
4. Integration API and event contract proposal.
5. Security and trust-boundary documentation.
6. Anti-duplication rules.
7. Existing implementation overlap assessment.
8. Recommended backlog changes.
9. Architecture decisions requiring human approval.

## 10. Execution constraints

- Do not merge the three repositories.
- Do not create a shared runtime or shared database.
- Do not rewrite the existing architecture.
- Do not introduce unnecessary microservices.
- Do not implement integrations yet.
- Do not invent existing capabilities that are not supported by the repository.
- Distinguish current implementation from future architectural intent.
- Preserve existing decisions unless a documented conflict requires review.
- Flag any disagreement between this product-boundary specification and existing project architecture.

First perform the assessment and documentation alignment. Stop before making application-code changes and request human review.

The final result must make it unambiguous what this product owns, what it consumes from the other products, what it exposes to them and what it must never duplicate.
