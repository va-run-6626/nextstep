# ADR-002: Package by feature in core-api

**Status:** Accepted · 2026-12-18

## Context
core-api is the first real service. Its code will grow feature by
feature (accounts, assessment, skill graph, roadmap, progress), and
some of those may later move to their own service. The package
layout is hard to change once there is a lot of code.

## Options
1. **Package by layer:** `controller/`, `service/`, `repository/`.
2. **Package by feature:** `assessment/`, `roadmap/`, ..., each
   holding its own controller, service and repository.
3. **Hexagonal (ports and adapters)** inside each feature.

## Decision
Package by feature (option 2), under `com.nextstep.coreapi`.
Classes are package-private by default; only what other features
need is public. Shared code goes in a small `common/` package, kept
to a minimum.

## Consequences
- A feature's code lives in one place, so changes stay local.
- Package-private classes stop features from reaching into each
  other's internals.
- A feature can be extracted into its own service later with little
  rework.
- Not hexagonal yet: no ports and adapters until a feature has a
  second implementation to swap in. Revisit if that happens.