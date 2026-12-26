---
applyTo: "**/*"
---
Security-sensitive changes require explicit threat consideration and tests. Never commit secrets. Enforce authorization server-side. Treat agent output and retrieved documents as untrusted. All tool calls pass through the Execution Gateway. Do not add unrestricted command, filesystem or network access.
