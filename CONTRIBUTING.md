# Contributing

Thank you for your interest in contributing! This project is mainly developed by its maintainer, but
contributions from others are welcome.

Before contributing, please read the
[Code of Conduct](https://github.com/MorjaHome/.github/blob/main/CODE_OF_CONDUCT.md) of the `MorjaHome` organization
and make sure you understand it.

| Table of Contents                                               |
| :-------------------------------------------------------------- |
| [Roles](#roles)                                                 |
| [Bug Reports and Feature Ideas](#bug-reports-and-feature-ideas) |
| [Branching](#branching)                                         |
| [Commit Messages](#commit-messages)                             |
| [Pull Requests](#pull-requests)                                 |
| [Changelog](#changelog)                                         |
| [Releases](#releases)                                           |
| [Local Development](#local-development)                         |
| [Code Conventions](#code-conventions)                           |
| [AI Agents](#ai-agents)                                         |
| [Dependency Updates](#dependency-updates)                       |

---

## Roles

- **Maintainer**: Responsible for the direction of the project, reviews and merges pull requests and
  plans and executes releases. Current maintainer: [@MoritzRohleder](https://github.com/MoritzRohleder)
- **Contributors**: Everyone who contributes to the project through issues or pull requests.

---

## Bug Reports and Feature Ideas

Questions, ideas, problems and accessibility barriers are reported in the
[GitHub Discussions](https://github.com/MorjaHome/WeddingWebsite/discussions), using the form of the matching
category. Before starting a discussion, please check whether a similar discussion or issue already exists.

- **Problems**: Describe the problem as detailed as possible. Include the steps to reproduce it,
  the expected and the actual behavior, and screenshots or logs if available.
- **Ideas**: Describe what you would like to achieve and why. Context helps to understand your idea
  without many follow-up questions.

[GitHub Issues](https://github.com/MorjaHome/WeddingWebsite/issues) are created by the maintainers and
developers of the project for planned work, using the following forms:

- **Requirement implementation**: implementing requirements of the [specification](docs/specification/README.md),
  with acceptance criteria.
- **Bug**: fixing a confirmed bug, usually created from a discussion.
- **Task**: other work, e.g. on the CI, refactorings, dependencies or documentation.

> [!IMPORTANT]
> Discussions and issues are public. We recommend not to include personal data of wedding guests, the couple or
> yourself, also not in screenshots or logs. If you share personal data anyway, you do so on your own
> responsibility: it is visible to everyone, it is not protected in any way and the maintainers are not responsible for
> what happens with it. You can edit your posts at any time, but earlier versions remain visible in the edit history. To
> remove personal data completely, e.g. by deleting a post or its edit history, contact the maintainers.
> Security vulnerabilities must **not** be reported publicly. See the [Security Policy](SECURITY.md).

---

## Branching

We use a branching model based on [Git Flow](https://nvie.com/posts/a-successful-git-branching-model/).

| Branch      | Purpose                                                       | Created from | Merged into                |
| ----------- | ------------------------------------------------------------- | ------------ | -------------------------- |
| `master`    | Released versions only. Every merge is tagged with a version. | –            | –                          |
| `develop`   | Integration branch for the next release.                      | `master`     | –                          |
| `feature/*` | New features                                                  | `develop`    | `develop`                  |
| `bugfix/*`  | Fixes for bugs that are not yet released                      | `develop`    | `develop`                  |
| `docs/*`    | Documentation changes                                         | `develop`    | `develop`                  |
| `chore/*`   | Other maintenance tasks                                       | `develop`    | `develop`                  |
| `release/*` | Preparation of a release                                      | `develop`    | `master` **and** `develop` |
| `hotfix/*`  | Urgent fixes for a released version                           | `master`     | `master` **and** `develop` |

In most cases you will only work with `feature/*`, `bugfix/*`, `docs/*` or `chore/*` branches.

### Branch Names

Branches are named after the issue they belong to, in lowercase with hyphens:

- `feature/<issue-number>-<short-name>`, e.g. `feature/12-configurable-rsvp-questions`
- `bugfix/<issue-number>-<short-name>`
- `docs/<issue-number>-<short-name>`
- `chore/<issue-number>-<short-name>`
- `hotfix/<issue-number>-<short-name>`

If no issue exists for the branch, the issue number is optional.

Release branches are named after the version they prepare, in lowercase with hyphens:

- `release/<version>`, e.g. `release/1.0.0`

Branches created by AI agents follow their own convention, see [AI Agents](#ai-agents).
Branches created by Dependabot follow its own convention, see [Dependency Updates](#dependency-updates).

---

## Commit Messages

Commit messages follow the [Conventional Commits](https://www.conventionalcommits.org/) specification:

```
<type>(<optional scope>): <short description>

[optional body]

[optional footer(s), e.g. Closes #12]
```

- The **type** is mandatory and followed by the optional scope, an optional `!` and a colon and space.
- The **scope** is a noun describing the affected part of the codebase, e.g. `rsvp`, `upload` or `host`.
- The **description** is written in lowercase, in the imperative mood and without a period at the end
  (e.g. `add`, not `added` or `adds`).
- The **body** is optional, free-form and begins one blank line after the description.
- **Footers** are optional and begin one blank line after the body. Each footer consists of a token
  followed by `: ` or ` #` and a value, e.g. `Closes #12` or `Co-Authored-By: Name <mail>`.
  Whitespace in tokens is replaced by `-`, except for `BREAKING CHANGE`.

| Type       | Used for                                                                                |
| ---------- | --------------------------------------------------------------------------------------- |
| `feat`     | A new feature                                                                           |
| `fix`      | A bug fix                                                                               |
| `docs`     | Documentation only                                                                      |
| `style`    | Formatting only, without changing the behavior (e.g. whitespace, line breaks, comments) |
| `refactor` | Code changes that neither fix a bug nor add a feature                                   |
| `test`     | Adding or changing tests                                                                |
| `build`    | Build system or dependencies                                                            |
| `ci`       | CI configuration                                                                        |
| `chore`    | Other maintenance tasks                                                                 |

Examples:

```
feat(rsvp): add configurable questions
fix(upload): resume interrupted video uploads
docs: add contributing guidelines
```

### Changes of Multiple Types

Each commit has exactly one type. If a change consists of several types of work, e.g. a refactoring,
documentation and a new feature, split it into multiple commits in a logical order:

```
refactor(rsvp): extract form validation into service
docs(adr): add decision record on storing answers as JSON
feat(rsvp): add configurable questions
```

`git add -p` or the commit dialog of your IDE help to commit only parts of your changes.

### Breaking Changes

As frontend and backend are always released together, changes of the internal API between them are
**not** breaking changes. A change is breaking if it requires an action from users or hosts of
the website or breaks something that was working before, for example:

| Area          | Example                                                                 |
| ------------- | ----------------------------------------------------------------------- |
| Public URLs   | The format of upload links changes and printed QR codes no longer work  |
| Configuration | An environment variable is renamed or a new mandatory variable is added |
| Data          | A migration requires a manual step or changes or deletes existing data  |
| Features      | A feature is removed or behaves fundamentally differently               |
| Operation     | A new container or service is required, or a volume changes             |

Breaking changes are marked in two ways:

1. A `!` directly before the colon in the type/scope prefix (mandatory), so the breaking change is
   visible in every commit list.
2. A `BREAKING CHANGE:` footer (mandatory), describing what users or hosts have to do.
   The token has to be written in uppercase. `BREAKING-CHANGE:` is a synonym.

```
feat(upload)!: change upload link format

Upload links now use /u/{token} instead of /upload/{token}.

BREAKING CHANGE: Printed QR codes with the old link format no longer work.
Regenerate and reprint all upload QR codes.
```

---

## Pull Requests

1. Create a branch following the [branch names](#branch-names) convention.
2. Make your changes and add an entry to the [Changelog](#changelog) if the change is noticeable for users
   or hosts of the website, or if it changes one of the project documents (e.g. the README,
   these Contributing Guidelines or the Security Policy).
3. Open a pull request into the base branch of your branch type (usually `develop`).
   - The **title** follows the [Conventional Commits](#commit-messages) format, as it becomes the commit
     message when the pull request is squashed.
   - The **description** explains what was changed and why, and links the related issue
     (e.g. `Closes #12`).

   Example:

   ```
   Title:        feat(rsvp): add configurable questions

   Description:  Adds the possibility for the host to define the questions of the RSVP form.
                 Supported question types are text, yes/no, single choice, multiple choice and number.

                 Closes #12
   ```

4. All automated checks have to pass.
5. The maintainer reviews the pull request and either merges it or requests changes.

### Scope of a Pull Request

As a pull request is squashed into a single commit, it also has a single type. Cut pull requests as follows:

| Situation                                                                                        | Approach                                                                                                                   |
| ------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------- |
| A small refactoring or documentation (e.g. a decision record) that is only needed for the change | One pull request with separate commits. The title uses the most significant type (`feat` or `fix` before all other types). |
| A larger refactoring or a refactoring that affects more than the change                          | A separate `refactor` pull request that is merged first                                                                    |
| Small changes noticed during the work, unrelated to it (e.g. a typo, an outdated sentence)       | May be included in the running pull request as separate commits and are listed in its description                          |
| Larger changes unrelated to each other                                                           | Separate pull requests                                                                                                     |

The individual commit messages are kept in the body of the squashed commit.

### Merge Strategy

| Pull request                                                                     | Strategy             | Reason                                                                                                        |
| -------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------- |
| `feature/*`, `bugfix/*`, `docs/*`, `chore/*`, `ai/*`, `dependabot/*` → `develop` | **Squash and merge** | One commit per change keeps the history of `develop` clean.                                                   |
| `release/*`, `hotfix/*` → `master` / `develop`                                   | **Merge commit**     | Keeps `master` and `develop` in a shared history. Squashing would cause conflicts on every following release. |

---

## Changelog

All notable changes to the last released version are documented in the [Changelog](CHANGELOG.md). It is based on
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and extended by a fixed list marker per category,
so the type of each entry is also visible in the raw file:

| Category         | Marker | Used for                           |
| ---------------- | ------ | ---------------------------------- |
| `### Added`      | `+`    | New features                       |
| `### Changed`    | `*`    | Changes in existing functionality  |
| `### Deprecated` | `*`    | Features that will be removed soon |
| `### Fixed`      | `*`    | Bug fixes                          |
| `### Security`   | `*`    | Fixed vulnerabilities              |
| `### Removed`    | `-`    | Removed features                   |

New entries are always added to the `## [Unreleased]` section. Empty categories are omitted.
Entries of [breaking changes](#breaking-changes) are prefixed with `**BREAKING:**`, e.g.
`* **BREAKING:** Upload links now use the format /u/{token}`.
Besides changes of the application, changes of the project documents (e.g. the README, these Contributing
Guidelines or the Security Policy) are documented as well.
Architecture decision records (ADRs) and changes of the functional specification do not require a changelog entry.

---

## Releases

Releases are planned and executed by the maintainer only. Each release is tracked as a GitHub milestone.

1. A `release/<version>` branch is created from `develop`. The version follows
   [Semantic Versioning](https://semver.org/) (see [Versioning](#versioning)).
2. The release is checked for completeness: every issue of the milestone is closed or moved to another milestone, no
   requirement implemented by the release is still marked as planned in the
   [specification](docs/specification/README.md), and the documentation (e.g. the design, the configuration for
   operators and the base legal texts) describes the state of the release. Findings are fixed in the release branch or
   planned as issues.
3. The version in `backend/pom.xml` is set to the new version, e.g. with
   `./mvnw versions:set -DnewVersion=<version> -DgenerateBackupPoms=false` in `backend/`.
4. The `[Unreleased]` section of the changelog is renamed to the new version with the release date.
   A new, empty `## [Unreleased]` section is added above it and the comparison links at the end of the
   changelog are updated.
5. The expiry date in the `security.txt` of the website is updated to one year after the release date.
6. The release branch is merged into `master` and back into `develop`. Pull requests into `master` have to be up to
   date with `master`. As the merge commit of the previous release only exists on `master`, the pull request of the
   release branch is usually behind `master` and is updated first with "Update branch" (which merges `master` into
   the release branch), so that the required checks run again on the updated branch.
7. A GitHub release is created as a **draft** with the changelog entries of the version. The tag is set
   to the merge commit on `master` and created when the release is published. Publishing the draft only
   after reviewing it avoids wrong tags, as release tags are protected and cannot be changed afterwards.
8. The milestone of the release is closed.

### Versioning

Versions follow [Semantic Versioning](https://semver.org/): `MAJOR.MINOR.PATCH`.

| Change               | Before `1.0.0` | From `1.0.0` on |
| -------------------- | -------------- | --------------- |
| Breaking change      | `MINOR`        | `MAJOR`         |
| New feature (`feat`) | `MINOR`        | `MINOR`         |
| Bug fix (`fix`)      | `PATCH`        | `PATCH`         |

Version `1.0.0` marks the first productive state of the website. Until then, anything may change at any time.

The version is maintained in `backend/pom.xml` only
([ADR-0023](docs/adr/0023-maintain-release-version-in-backend-pom.md)). It is set in the release branch, and in the
hotfix branch for a hotfix, so `develop` contains the last released version between two releases. Until the first
release, the version is `0.0.0`. The frontend has no version of its own, as it is released as part of the image.

Release tags have the format `v<version>`, e.g. `v1.0.0`, and pre-releases `v1.0.0-rc.1`.
Other tags starting with `v` must not be created.

---

## Local Development

You need a JDK 25, Node.js in the version of [`.nvmrc`](.nvmrc) and Docker.

The backend is started with the shared run configuration `WeddingWebsiteApplication` of IntelliJ IDEA (stored in
[`.run/`](.run)) or in `backend/` with:

```sh
./mvnw spring-boot:run
```

On startup, Spring Boot starts PostgreSQL with [`backend/compose.yaml`](backend/compose.yaml). Docker has to be running
and port 5432 has to be free, e.g. a locally installed PostgreSQL has to be stopped. The run configuration starts the
backend in `backend/`, as Spring Boot looks for the Compose file in the working directory. Started in the root of the
repository, it would use the [`compose.yaml`](compose.yaml) for operators instead.

The frontend is developed with the development server of the Angular CLI, started in `frontend/` with `npm start`.

To check how the backend serves the frontend, build the frontend with `npm run build` in `frontend/`, copy the content
of `frontend/dist/weddingwebsite/browser/` to `backend/src/main/resources/static/` and restart the backend. The
directory is ignored by Git. The website is then available at `http://localhost:8080`.

To check the container image, copy [`.env.example`](.env.example) to `.env`, set the passwords and run in the root of
the repository:

```sh
docker compose build
docker compose up -d
```

This starts the image with PostgreSQL as an operator would run it, also at `http://localhost:8080`. Stop the backend
started from the IDE before, as both use port 8080. `docker compose down` stops the containers and keeps the data,
`docker compose down -v` also deletes it. The users and passwords of the database are only applied when the database
is created, so after changing them in the `.env` file, the data has to be deleted with `docker compose down -v`.

---

## Code Conventions

Rules for code, tests and project structure are documented in the
[Code Conventions](docs/conventions/code-conventions.md).

### Pre-commit Hook

A pre-commit hook formats the staged files before each commit
([ADR-0021](docs/adr/0021-run-pre-commit-hook-with-husky-and-lint-staged.md)). It is installed automatically when the
tools of the repository root are installed:

```sh
npm install
```

The hook formats Java files with Spotless, fixes TypeScript and HTML files of the frontend with ESLint and formats all
other files with Prettier. ESLint needs the packages of the frontend, so `npm install` is also run in `frontend/`
once. If ESLint reports a finding that it cannot fix, the commit is stopped and the finding is shown.

- Do not skip the hook with `git commit --no-verify`. The CI checks the formatting anyway.
- If a partially staged file cannot be formatted without touching the changes that are not staged, the commit is
  stopped. Stage the whole file or format it first with `npm run format`, then commit again.
- If Node.js is installed with a version manager (e.g. fnm or nvm), a commit from the IDE may fail with
  `command not found`, as the IDE does not load the version manager. Add the setup of the version manager to
  `~/.config/husky/init.sh` (on Windows `C:\Users\<user>\.config\husky\init.sh`), e.g. `eval "$(fnm env --shell bash)"`
  for fnm. The file must use LF line endings. Husky runs it before every hook.

---

## AI Agents

This repository is also worked on with AI coding agents. The rules for all agents are defined in
[AGENTS.md](AGENTS.md). Agent-specific files may add details and take precedence in case of a contradiction.
In short: agents only change code when explicitly asked, work on `ai/<agent>/<name>` branches and never
merge their own pull requests. Every change made by an agent is reviewed by the maintainer.

---

## Dependency Updates

Dependencies are kept up to date with [Dependabot](https://docs.github.com/en/code-security/dependabot), configured
in [`.github/dependabot.yml`](.github/dependabot.yml). Every Tuesday night, Dependabot checks the Maven dependencies
of the backend, the npm dependencies of the frontend, the GitHub Actions and the repository-wide tools in the root
`package.json` (e.g. Prettier) and opens pull requests against `develop`:

- Minor and patch updates are grouped into one pull request per area.
- Every major update gets its own pull request.
- Commit messages and pull request titles use `build(deps)` for the backend and the dependencies of the frontend,
  `build(deps-dev)` for the development dependencies of the frontend and the tools and `ci(deps)` for GitHub Actions.
- Branches are named `dependabot/backend/<update>`, `dependabot/frontend/<update>`, `dependabot/tools/<update>` and
  `dependabot/ci/<update>`.
- An update of Prettier can change the formatting, so the formatting check of the pull request fails. In this case,
  the files are formatted with `npm run format` on the branch of the pull request.
- Dependabot does not open major updates of Angular and `angular-eslint` and no minor or major updates of TypeScript.
  The maintainer runs these updates with `ng update` in `frontend/`, which also migrates the code to changed APIs and
  updates TypeScript to a version that Angular supports.

Security updates are opened as soon as a vulnerability is known, independent of the schedule.

The maintainer reviews these pull requests like any other and merges them with squash. They need no changelog entry,
unless the update changes something users notice.
