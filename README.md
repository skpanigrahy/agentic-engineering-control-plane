# AECP — Agentic Engineering Control Plane

A portable, configurable control plane for managing AI-assisted engineering work across personal and enterprise deployments.

## Deployment targets
- Personal Local: Docker-based local deployment.
- Personal Cloud: independently deployed personal infrastructure.
- Enterprise Corporate: independently deployed inside an approved corporate environment.

One source codebase; independent deployments, databases, credentials, artefacts, agent memory and integrations.

## Architecture baseline
- Frontend: React, TypeScript, Vite.
- Backend: Java 21, Spring Boot, Maven.
- Persistence: PostgreSQL first; Oracle compatibility as a tested provider.
- Workflow canvas: React Flow.
- Live updates: Server-Sent Events initially.
- Agent integration: adapter contracts for mock, generic REST, LangGraph, CrewAI and MCP.
- Deployment: Docker Compose initially; cloud/corporate deployment profiles later.

## Important security boundary
Do not place corporate source code, credentials, internal documents, logs or data in personal services or repositories. Corporate source intake, dependencies, builds and deployment must follow organizational policy and approval. This repository is a generic product baseline, not an authorization to deploy it at work.

## Quick start
See `docs/DEVELOPMENT_SETUP.md` and `docs/IMPLEMENTATION_BACKLOG.md`.

## Copilot
Open this repository in VS Code and use GitHub Copilot Agent Mode. Start with Prompt 0 in `.github/prompts/`.

## Status
Architecture and implementation starter pack. The application is not yet implemented or production-ready.
