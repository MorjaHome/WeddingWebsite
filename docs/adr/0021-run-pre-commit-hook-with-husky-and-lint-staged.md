---
status: accepted
date: 2026-12-20
decision-makers: MoritzRohleder
---

# Run the pre-commit hook with Husky and lint-staged

## Context and Problem Statement

A pre-commit hook formats the changed files before each commit
([ADR-0013](0013-enforce-formatting-with-tools.md)). Git runs hooks from `.git/hooks/`, which is not part of the
repository, so the hook has to be installed on every machine. The hook works on the whole repository: Java files are
formatted by Spotless, all other files by Prettier, and TypeScript is checked by ESLint. Prettier and the other
repository-wide tools are installed in the `package.json` of the root
([ADR-0020](0020-manage-repository-tools-in-root-package.md)).

How is the pre-commit hook installed and run?

## Decision Drivers

- The hook is installed automatically when the tools are installed, without an additional manual step.
- Only the staged changes are formatted. Changes that are not staged yet are neither formatted nor committed.
- The hook works on Linux, macOS and Windows, also when committing from the IDE.
- The setup is easy to understand and suitable for the template of further projects of the organization.

## Considered Options

- Husky and lint-staged
- Git's `core.hooksPath` with lint-staged
- Git's `core.hooksPath` with own shell scripts
- The pre-commit framework

## Decision Outcome

Chosen option: "Husky and lint-staged", because it installs the hook automatically with `npm install`, only formats
the staged changes and provides a documented way to make Node.js available to hooks started from the IDE.

- Husky and lint-staged are installed in the `package.json` of the root. Its `prepare` script installs the hook when
  `npm install` or `npm ci` is run.
- The hook in `.husky/pre-commit` runs lint-staged. The configuration in `lint-staged.config.js` runs, one after
  another:
  1. Spotless for the Java files of the backend, if Java files are staged,
  2. ESLint with `--fix` for the TypeScript and HTML files of the frontend,
  3. Prettier for all staged files it supports.
- Findings of ESLint that cannot be fixed automatically stop the commit.
- There is no pre-push hook. A pre-push hook cannot change the commits that are pushed, so it could only repeat
  checks that the pre-commit hook and the CI already perform.

### Consequences

- Good, because the hook is installed together with the tools, without an additional command.
- Good, because lint-staged hides changes that are not staged and restores them afterwards, so only the committed
  changes are formatted.
- Good, because ESLint findings are reported when committing instead of in the CI.
- Bad, because two additional packages are installed in the root.
- Bad, because a commit of Java files takes a few seconds longer, as Spotless is started through Maven. Spotless
  formats all Java files of the backend, as its file filter cannot be passed reliably on all platforms.
- Bad, because the commit is stopped if formatting a partially staged file changes lines next to changes that are
  not staged, as lint-staged cannot restore them then. The file has to be formatted or staged completely.
- Bad, because the hook can be skipped with `git commit --no-verify`. The CI still checks the formatting.

### Confirmation

The CI checks the formatting with `spotless:check`, `prettier --check` and `eslint`, so commits that skipped the hook
are detected in the pull request.

## Pros and Cons of the Options

### Husky and lint-staged

[Husky](https://typicode.github.io/husky/) sets Git's `core.hooksPath` to its own folder when `npm install` is run.
[lint-staged](https://github.com/lint-staged/lint-staged) runs commands on the staged files only.

- Good, because the hook is installed automatically.
- Good, because Husky reads a startup file in which the path to Node.js can be set, e.g. for Node.js installed with
  a version manager and hooks started from the IDE.
- Good, because both tools are widely used and documented.
- Bad, because Husky is an additional package for a task that `git config` can also do.

### Git's `core.hooksPath` with lint-staged

The hook scripts are stored in a folder of the repository, and a `prepare` script runs
`git config core.hooksPath <folder>`.

- Good, because only lint-staged is needed as an additional package.
- Bad, because making Node.js available to hooks started from the IDE has to be solved separately.

### Git's `core.hooksPath` with own shell scripts

- Good, because no additional package is needed.
- Bad, because handling partially staged files has to be implemented by hand, which is error-prone.

### The pre-commit framework

The [pre-commit framework](https://pre-commit.com/) installs and runs hooks configured in a YAML file.

- Good, because it is independent of the programming language.
- Bad, because it requires Python only to run the hooks.

## More Information

- The formatting tools and the CI checks are defined in [ADR-0013](0013-enforce-formatting-with-tools.md).
- [Husky: How to use Node.js version managers and GUI clients](https://typicode.github.io/husky/how-to.html)
