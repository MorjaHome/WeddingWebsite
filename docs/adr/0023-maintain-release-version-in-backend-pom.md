---
status: accepted
date: 2026-12-21
decision-makers: MoritzRohleder
---

# Maintain the release version in the `pom.xml` of the backend

## Context and Problem Statement

Releases follow Semantic Versioning and are tagged with `v<version>` on `master` (see the release process in
[CONTRIBUTING.md](../../CONTRIBUTING.md#releases)). Frontend and backend are released together as one image
([ADR-0002](0002-deliver-spring-boot-and-angular-as-single-image.md)), so a release has exactly one version. Until
now, the `pom.xml` of the backend contained `0.1.0-SNAPSHOT` and the `package.json` of the frontend `0.0.0`, which
contradicted each other.

Where is the version of a release maintained?

## Decision Drivers

- There is exactly one place that defines the version of a release.
- The version can be seen in every state of the repository, also on `master`.
- The release process stays simple and does not require additional tools.
- The version and the release tag must not diverge, as release tags are protected and cannot be changed.

## Considered Options

- The `pom.xml` of the backend
- The release tag, passed to Maven as `${revision}`
- A release tool that derives the version from the commits

## Decision Outcome

Chosen option: "The `pom.xml` of the backend", because the version can be seen in every state of the repository and
the release process only needs one additional, simple step.

- The `<version>` of the `pom.xml` is the only version of the project. It has no `-SNAPSHOT` suffix.
- The version is set in the release branch or the hotfix branch, before it is merged into `master`. The merge back
  into `develop` brings it to `develop`, so `develop` contains the last released version between two releases.
- Until the first release, the version is `0.0.0`.
- The frontend has no version of its own, as it is only delivered as part of the image. The `version` field of its
  `package.json` is omitted.

### Consequences

- Good, because the version is defined in one place and can be seen in the code of every branch.
- Good, because local builds and builds of every branch know the version.
- Good, because no additional tool and no additional Maven plugin are needed.
- Bad, because setting the version is a manual step of the release process that can be forgotten.
- Bad, because the version and the release tag are maintained separately and can diverge.
- Neutral, because a build of `develop` shows the last released version, although it contains later changes.

### Confirmation

The release tag is created with the version of the `pom.xml`. A check in the CI that verifies the version of the
`pom.xml` before a merge into `master` is added together with the release workflow.

## Pros and Cons of the Options

### The `pom.xml` of the backend

The version is written into the `pom.xml` in the release branch, e.g. with
`./mvnw versions:set -DnewVersion=1.2.0 -DgenerateBackupPoms=false`.

- Good, because the version can be seen in the code.
- Good, because Maven and Spring Boot use it without additional configuration.
- Bad, because it is a manual step and has to match the release tag.

### The release tag, passed to Maven as `${revision}`

The `pom.xml` contains `<version>${revision}</version>` with a default value, and the release workflow passes the
version of the tag with `-Drevision=<version>`
([Maven CI friendly versions](https://maven.apache.org/guides/mini/guide-maven-ci-friendly.html)).

- Good, because the version is only defined by the tag, so it cannot diverge from it.
- Good, because no commit is needed to change the version.
- Bad, because the version cannot be seen in the code, not even on `master`.
- Bad, because only the build of the tag knows the version, all other builds use the default value.

### A release tool that derives the version from the commits

Tools like release-please or semantic-release derive the next version from the Conventional Commits, update the
version in all files and write the changelog.

- Good, because versions and changelog are maintained automatically.
- Bad, because they do not fit Git Flow with release branches and the changelog that is written by hand.
- Bad, because they add a tool and its configuration for a few releases.

## More Information

- The version of the API is independent of the release version (see the
  [code conventions](../conventions/code-conventions.md#urls)). It is decided separately when the API client is
  generated ([ADR-0010](0010-generate-api-client-from-openapi.md)).
- Writing the version into the jar (Spring Boot `build-info`) is decided together with the image and the release
  workflow.
