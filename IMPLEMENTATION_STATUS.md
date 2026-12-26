# Implementation Status

**Current release:** 0.1.0  
**Status:** Architecture baseline and repository bootstrap only.

## Completed

- Product scope and edition model documented.
- Portable source-code strategy documented.
- Architecture diagrams added.
- Repository layout established.
- Copilot engineering instructions and prompts added.
- Initial Maven and frontend scaffolding added.
- M0 architecture review completed and recorded in `docs/M0_ARCHITECTURE_VALIDATION.md`.
- Implementation backlog restored at `docs/IMPLEMENTATION_BACKLOG.md`.

## M0 evidence

- JDK 21.0.7 was used for Maven validation; Maven 3.9.9 enforcer rules passed Java and Maven requirements.
- The Spring Boot Maven plugin is explicitly pinned to Spring Boot 3.3.5.
- Maven Enforcer banned dependencies on `aecp-app`; the rule passed for all reactor modules.
- Startup validation now checks edition, environment and database provider values and fails closed for enterprise infrastructure references.
- Unit tests and an ArchUnit test were added, but they have not yet been re-run after the final edits.
- React Router was upgraded from an affected range to exact version 7.18.8.
- Frontend `npm run build` passed after the upgrade.
- Fresh `npm audit --omit=dev` reported zero production vulnerabilities after the upgrade.
- Maven Wrapper clean-cache rerun was not completed in this remediation checkpoint.
- The five required cross-product governance documents are missing; no cross-product responsibility decisions are being invented.

## M0 review status

M0 remains pending. Before M1, the Maven Wrapper rerun, post-edit Java test run and the cross-product documentation alignment must be resolved. Database provider implementation and provider integration tests also remain outside M0.

## Not yet implemented

- Authentication and authorization.
- Project, agent, task and workflow business features.
- Database migrations and provider tests.
- Agent execution gateway and adapters.
- Approval centre.
- Artefact storage.
- Observability dashboards.
- Cloud and enterprise deployment.

## Rule

Only mark a feature complete after implementation, relevant tests, and evidence are recorded.
