# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).
Each category uses a fixed list marker: `+` for Added, `-` for Removed and `*` for all other categories.
See [Contributing](CONTRIBUTING.md#changelog) for details.

## [Unreleased]

### Added
+ Project documentation: README, contributing guidelines, code of conduct, security policy and changelog
+ Context files for AI coding agents (`AGENTS.md`, Copilot and Claude instructions)
+ Code conventions for formatting, license headers, naming, documentation, error handling, backend, frontend,
  database, API, testing, logging and security
+ EditorConfig with the basic editor settings
+ Code owners file
+ Exported repository rulesets for `develop`, `master` and release tags
+ Templates for pull requests, issues (requirement implementation, bug, task) and discussions (problem with the
  website, accessibility barrier, ideas)
+ Git ignore rules for IDE, operating system and local environment files
+ Backend skeleton with Spring Boot 4.2 and Java 25, built with the Maven Wrapper
+ PostgreSQL 18 for local development via Docker Compose and for integration tests via Testcontainers
+ Dependabot for weekly dependency updates
+ Prettier for formatting all files except Java
+ Frontend skeleton with Angular 22, Angular Material, Transloco for German and English and ESLint
+ Pre-commit hook that formats the staged files and fixes findings of ESLint
+ Test coverage of the backend and the frontend shown in pull requests with Codecov
+ Release version maintained only in the `pom.xml` of the backend and set in the release process
+ Completeness check of the specification and the documentation as a step of every release
+ Codecov badge in the README
+ Frontend served by the backend, with routes of the frontend forwarded to its `index.html`
+ Security configuration that permits the frontend and the health check and requires a login for the API and the
  other actuator endpoints
+ Code conventions to annotate every package with `@NullMarked` of JSpecify, to write JavaDoc for every package, type
  and method and for the tags used in JavaDoc
+ Shared IntelliJ IDEA run configuration of the backend and instructions for local development
+ Container image with the backend and the built frontend, running as a non-root user
+ Docker Compose file and environment template for operators, with separate database users for the migrations and
  the application
+ Image build in the CI for every pull request and Dependabot updates of the base images

[Unreleased]: https://github.com/MorjaHome/WeddingWebsite/commits/develop
