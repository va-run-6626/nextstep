# M3 · CI with GitHub Actions (2026-12-18)

**Built:** `.github/workflows/ci.yml` runs on every PR to main:
checkout, setup-java (Temurin 25), setup-gradle (cache), then
`./backend/gradlew -p backend build`. A concurrency group cancels
outdated runs on the same branch. Spotless with Google Java Format
fails the build on badly formatted code. A ruleset on main requires
a PR and a green `backend` check, and blocks force pushes.

**What broke:**
- setup-java failed with "cannot find distribution", because I put
  the setup-gradle line between setup-java and its `with:` block, so
  `distribution` belonged to setup-gradle instead. Fixed by moving
  setup-gradle below setup-java's `with:` block.
- spotlessCheck failed with "no repositories defined", because the
  Spotless plugin comes from the Gradle Plugin Portal, but the
  formatter it needs is a library on Maven Central, and no repository
  was declared in build.gradle.kts. Fixed by adding a `repositories`
  block with `mavenCentral()`.
- A red draft PR looked "blocked" even before the ruleset, because a
  draft PR can't be merged at all until it's marked ready for review,
  so the lock was only testable after that.
- A `paths:` filter plus the required check would leave a README-only
  PR stuck forever, because the required check needs a CI run, and
  the paths filter skips CI when no listed path changes. The PR keeps
  waiting for a run that never happens. Fixed by removing `paths:`.

**Measured:** the build step went from 30s to 23s with the Gradle
cache. The gain is small because there are no real dependencies to
cache yet. Re-measure in M4.

**Decided:** Spotless with Google style, because no unformatted code
should reach main, so reviews focus on logic, not spacing. No paths
filter, because a required check must run on every PR, and a full run
is only ~30s on free minutes. The web app job waits for M8, because
there is no web app yet.

**Next time I'd:** read the failing step's error line before changing
anything, and write down what it says.