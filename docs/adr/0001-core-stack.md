# ADR-001: Core stack

## Status
Accepted (2026-12-16)

## Context
NextStep is built by one developer over roughly a year, then runs in
production with real users and payments. The stack must stay supported
through that period, run on free tiers while the repo is public, and
keep build/CI overhead low so time goes into the product.

## Options considered

### Java version
- 21 (LTS): widely deployed; supported for less time than 25.
- 25 (LTS): newest LTS, supported to 2030. Gradle supports it from 9.1.0
  (we run 9.8.2); Spring Boot 4.2 supports Java 17–27.
- 27 (non-LTS): ~6 months of updates; forces frequent upgrades.

### Spring Boot version
- 3.x: older line; would need a 3→4 migration mid-project.
- 4.2: OSS support to 2027-12; requires Java 17+; new project, so no
  migration cost from the Spring Framework 7 / Jackson 3 changes.

### Build tool
- Maven: simplest, most common, XML config.
- Gradle (Groovy DSL): flexible, but untyped scripts.
- Gradle (Kotlin DSL): typed build scripts, strong multi-module support
  and build caching.

### Repository layout
- One repo per service: independent, but cross-repo changes and CI
  setup multiply the overhead for a solo developer.
- Monorepo: API contract, backend, frontend and docs change together
  in one PR.

### CI
- Jenkins: self-hosted; I would run and patch the server.
- GitHub Actions: hosted, config lives in the repo; free for public
  repos, 2,000 min/month when private.

## Decision
- Java 25
- Spring Boot 4.2
- Gradle with Kotlin DSL
- Monorepo (backend/, web/, docs/)
- GitHub Actions, config in .github/workflows/

## Consequences
- Upgrade Spring Boot each minor release (~6 months) to stay in OSS support.
- Java upgrades only needed at the next LTS.
- Library compatibility with Boot 4.2 is checked when each library is
  introduced; if one lags, pin or substitute it and record that in an ADR.
- Kotlin DSL autocomplete in Codespaces not yet confirmed.
- CI must use path filters so web-only changes don't build the backend.
- When the repo goes private at MVP launch, CI minutes become a budget.