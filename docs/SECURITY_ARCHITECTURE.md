# Security Architecture

## Trust boundaries
- Browser to backend API.
- Backend to agent runtime.
- Execution Gateway to tools/MCP servers.
- Application to database and object storage.
- Deployment to identity and secrets providers.

## Mandatory controls
- Server-side authorization on every resource operation.
- Project-scoped access checks.
- Least privilege for users, agents and tools.
- Explicit tool allowlists.
- Approval policies for configured consequential actions.
- Idempotency for side-effecting operations.
- Rate limits, timeouts and bounded retries.
- Secret references rather than secret values in ordinary records.
- Audit events for access decisions and side effects.
- Treat retrieved content and agent output as untrusted.
- No unrestricted shell, filesystem or network execution.

## Enterprise boundary
Corporate deployment uses only approved identity, models, secrets, storage, tools and networks. No personal credentials, personal cloud dependencies or personal memory. Source intake and dependencies require corporate approval.
