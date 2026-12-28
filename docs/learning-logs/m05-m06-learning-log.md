# M5 and M6 · Assessment API and Testcontainers (2026-12-28)

**Built:** a user can save a skill assessment with skills and
interests, and read it back by id. A wrong request gets a clear
error that names the problem. A test saves an assessment, reads it
back and compares the two, using its own Postgres container.

**What broke:**
- A POST with `weeklyHours: 100` gave a 500, because nothing checked
  the value before the database `CHECK` refused it. Fixed by
  validating the request and returning a clean 400 that names the
  field.
- My save-and-read test failed only on `createdAt`, because Java made
  the time with 9 digits and Postgres stores 6. Fixed by cutting it
  to 6 digits in Java when the assessment is created.

**Measured:** both tests passed in CI on PR 15, and nobody started a
database by hand.

**Decided:**
- 404 for an unknown assessment id in the URL and 400 for an unknown
  skill id in the body, because the first is a wrong address and the
  second is wrong content.
- Layer folders inside each feature, because one change to a feature
  then stays in one place, and each class still has one clear job.

**Next time I'd:** run `git status` before every commit, and check
that the staged files match the commit message.