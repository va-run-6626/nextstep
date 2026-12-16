# Learning log

One entry per milestone: what I built, what broke, what I decided,
and what I'd do differently. Decisions in detail live in docs/adr/.

## M1 · Repo and first decisions (2026-12-16)

**Built:** monorepo skeleton (backend/, web/, docs/adr/, docs/api/),
Gradle 9.8.2 wrapper with one core-api module on a Java 25 toolchain,
ADR-001, README with a one-command build. Planned the work as GitHub
issues M1–M7 under the "Release 0 · Foundation" milestone, tracked on
a Project board. Merged via PR #8.

**What broke:**
- `gradle wrapper` failed twice: Gradle 9 needs a settings file before
  any task runs, and every included module must have a real directory.
- I nested `java { toolchain {} }` inside `plugins {}`. Applying a
  plugin and configuring it are separate blocks.
- The build failed on a machine without JDK 25 because nothing told
  Gradle where to download it. Fixed with the foojay resolver plugin.
- `git branch -d` refused after a rebase merge: rebasing creates new
  commit IDs. Verified with `git diff` before force-deleting.

**Decided:** Java 25 (newest LTS), Spring Boot 4.2, Gradle Kotlin DSL,
monorepo, GitHub Actions over Jenkins, trunk-based branches instead of
an integration branch. See ADR-001.

**Next time I'd:** check the whole compatibility chain
(JDK ↔ Gradle ↔ Boot) before writing any config, and read
"What went wrong" in an error before searching for a fix.