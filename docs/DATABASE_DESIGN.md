# Database Design Baseline

## Core entities
User, Role, Permission, UserRole, Project, ProjectMember, Agent, AgentCapability, AgentToolGrant, Task, TaskDependency, WorkflowDefinition, WorkflowVersion, WorkflowExecution, AgentSession, SessionEvent, ApprovalRequest, ApprovalDecision, Artefact, ArtefactVersion, AuditEvent, ModelUsage, ToolInvocation, Notification, ProjectCanvas.

## Rules
- UUID identifiers with provider-compatible mapping.
- Foreign keys and unique constraints.
- Created/updated timestamps and optimistic locking where needed.
- Index project_id, status, created_at and common lookup keys.
- Paginate collection endpoints.
- Do not persist large binary artefacts in relational rows.
- Avoid vendor-specific types in domain models.
- Keep provider-specific migrations separate.
- Flyway owns schema evolution; Hibernate uses validate.

## Provider testing
Run migrations and integration tests on PostgreSQL and Oracle. Verify UUID mapping, JSON strategy, pagination, transaction semantics, indexes, constraints and concurrency.
