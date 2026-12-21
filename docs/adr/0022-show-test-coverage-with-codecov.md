---
status: accepted
date: 2026-12-21
decision-makers: MoritzRohleder
---

# Show the test coverage in pull requests with Codecov

## Context and Problem Statement

The code conventions require that the test coverage is measured and shown in every pull request, as a target that
does not block a merge. The backend measures the coverage with JaCoCo, the frontend with Vitest through the test
builder of the Angular CLI. Until now, the coverage report of the backend was only uploaded as an artifact of the CI
run, and the coverage of the frontend was not measured.

How is the test coverage shown in pull requests?

## Decision Drivers

- The coverage of the backend and the frontend is visible in the pull request without downloading a report.
- The coverage of the changed lines is shown, as it says more about a pull request than the total coverage.
- The targets of the code conventions are shown, but do not block a merge.
- Little own code in the CI, so that the setup stays easy to maintain and can be reused in the template.
- It also works for pull requests of Dependabot.

## Considered Options

- Codecov
- Coveralls
- SonarQube Cloud
- Actions that write a pull request comment
- The summary of the CI job

## Decision Outcome

Chosen option: "Codecov", because it shows the coverage of both parts and of the changed lines in the pull request,
keeps a history and only needs one upload step per CI job.

- The backend job uploads `jacoco.xml`, the frontend job uploads `lcov.info`, each with its own flag (`backend`,
  `frontend`). The upload only runs if the tests pass, so that an incomplete report does not distort the coverage.
- The frontend measures the coverage of all TypeScript files under `src/`, also of files that no test loads.
- `codecov.yml` defines one status check per flag with the targets of the code conventions and a status check for
  the changed lines. All status checks are informational and never fail.
- The CI authenticates with a repository upload token, which is stored as an Actions secret and as a Dependabot
  secret, as pull requests of Dependabot only receive Dependabot secrets.
- A failed upload does not fail the CI job.

### Consequences

- Good, because the coverage of both parts and of the changed lines is shown as a comment and as status checks in
  every pull request.
- Good, because the coverage history and a line-by-line view are available on codecov.io, so the coverage report no
  longer has to be uploaded as an artifact.
- Good, because the CI only needs one step per job.
- Bad, because the project depends on an external service. If Codecov is not available, the coverage is not shown,
  but the CI still passes.
- Bad, because the Codecov GitHub App has to be installed and an upload token has to be stored in two places for
  every repository that uses this setup.
- Bad, because the coverage reports, file paths and commit data are sent to Codecov. The code is public and the
  reports contain no personal data.
- Bad, because the comparison with the base branch is only available once the base branch has a report.

### Confirmation

The coverage comment and the status checks of Codecov appear in every pull request after this decision has been
merged into `develop`.

## Pros and Cons of the Options

### Codecov

[Codecov](https://about.codecov.io/) is a service for test coverage that is free for public repositories.

- Good, because it shows the total coverage and the coverage of the changed lines per flag in a pull request comment
  and in status checks.
- Good, because it is widely used and documented.
- Bad, because it is an external service that needs a GitHub App and an upload token.

### Coveralls

[Coveralls](https://coveralls.io/) is a service for test coverage that is free for public repositories.

- Good, because it offers a pull request comment, status checks and a history.
- Bad, because it offers fewer options to show several parts of a repository separately.
- Bad, because it is an external service, like Codecov.

### SonarQube Cloud

[SonarQube Cloud](https://www.sonarsource.com/products/sonarcloud/) analyzes the code quality and imports the test
coverage.

- Good, because it also reports bugs, code smells, duplications and security hotspots and offers a quality gate.
- Bad, because it requires an additional analysis step for Java in the CI.
- Bad, because its analysis overlaps with CodeQL, ESLint and the code conventions, so it is a decision of its own.

### Actions that write a pull request comment

Actions like `madrapps/jacoco-report` and `davelosert/vitest-coverage-report-action` read the reports and write a
comment with the `GITHUB_TOKEN`.

- Good, because no external service and no account are needed.
- Bad, because the workflow needs write permissions for pull requests, which pull requests of Dependabot do not
  receive.
- Bad, because there is no history and the comparison with the base branch has to be built separately.

### The summary of the CI job

The coverage is written to the summary of the CI job.

- Good, because no additional permissions, actions or services are needed.
- Bad, because the coverage is not visible in the pull request itself, only in the details of the CI run.
- Bad, because the values have to be read from the reports with own scripts.

## More Information

- The targets of the coverage are defined in the [code conventions](../conventions/code-conventions.md#coverage).
- SonarQube Cloud may be reconsidered once there is more code to analyze.
