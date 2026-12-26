---
applyTo: "backend/**/*"
---
Use Flyway migrations and Hibernate schema validation. Keep common persistence portable. Isolate database-specific SQL, types and migrations. Test PostgreSQL and Oracle separately. Do not assume JSONB, UUID or pagination behavior is identical across providers.
