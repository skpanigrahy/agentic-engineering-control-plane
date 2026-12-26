# AECP System Architecture

## Context
AECP is a human-facing control plane over agent runtimes. It manages projects, tasks, agent registrations, workflows, execution sessions, approvals, artefacts and operational intelligence.

## Architecture style
Modular monolith with ports-and-adapters boundaries. Extract services only when scale, ownership or operational isolation justifies it and an ADR approves the change.

## Logical layers
1. Presentation: React application, canvas, dashboards, approval centre.
2. API: REST controllers, DTOs, validation and SSE.
3. Application: use cases and orchestration.
4. Domain: project, agent, task, workflow, session, approval and policy models.
5. Ports: repositories, agent execution, model provider, tool execution, identity, event and storage contracts.
6. Adapters: JPA providers, PostgreSQL, Oracle, mock/REST/framework agents, MCP, storage and identity providers.

## Module dependency rule
Domain must not depend on infrastructure or web frameworks. Application depends on domain and ports. Infrastructure implements ports. API invokes application services. Avoid cyclic module dependencies.

## Execution safety
Every agent/tool invocation passes through the Execution Gateway. The gateway evaluates identity, project membership, agent/tool grants, policy, approval state, argument validation, idempotency and rate limits. Results and evidence are persisted.

## Deployment
One source codebase, independently deployed:
- Personal local.
- Personal cloud.
- Enterprise corporate.

No cross-deployment data synchronization or shared secrets by default.
