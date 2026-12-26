# API Specification Baseline

Base path: `/api/v1`

Resource groups:
- `/auth`
- `/users`
- `/projects`
- `/projects/{projectId}/members`
- `/agents`
- `/tasks`
- `/workflows`
- `/workflows/{workflowId}/executions`
- `/sessions`
- `/sessions/{sessionId}/events`
- `/approvals`
- `/artefacts`
- `/analytics`
- `/audit`
- `/settings`

Standards:
- DTOs only; never expose JPA entities.
- Bean Validation.
- Consistent problem/error response.
- Pagination, sorting and filtering for collections.
- Correlation ID propagation.
- OpenAPI documentation.
- Authorization at service/resource boundary.
- SSE endpoint for authorized session updates.
