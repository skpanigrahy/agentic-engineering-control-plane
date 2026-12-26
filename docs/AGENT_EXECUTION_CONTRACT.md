# Agent Execution Contract

## Request
- executionId / idempotencyKey
- projectId
- taskId
- agentId
- requester identity reference
- input reference (avoid copying sensitive payloads unnecessarily)
- permitted tool grants
- timeout and resource limits
- policy context

## Events
QUEUED, STARTED, PROGRESS, TOOL_REQUESTED, TOOL_COMPLETED, WAITING_FOR_APPROVAL, COMPLETED, FAILED, CANCELLED.

## Result
- status
- output/artefact references
- structured summary
- error classification where applicable
- usage metadata where available
- verification evidence references

## Rules
Adapters receive only authorized, bounded requests. Adapter output is untrusted. Side effects require gateway authorization, idempotency and audit. Never store raw secrets in session records. Mock adapter must be deterministic enough for automated tests.
