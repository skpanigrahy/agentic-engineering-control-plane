# Deployment Guide

## Targets
- Personal local Docker deployment.
- Personal cloud deployment.
- Enterprise corporate deployment.

## Configuration selectors
- `AECP_EDITION=personal|enterprise`
- `AECP_ENVIRONMENT=local|cloud|corporate`
- `AECP_DATABASE=postgres|oracle`

These selectors are not secrets. Credentials are injected from environment/secret stores.

## Release package
Include source, wrapper scripts, lockfiles, Dockerfiles, Compose, migrations, docs, version manifest, dependency/license inventory and SBOM.

## Corporate deployment
Use approved source intake and dependency repositories. Review license/security scan results. Build and test within the approved corporate environment. Do not send corporate source, logs, artefacts or data to personal accounts.
