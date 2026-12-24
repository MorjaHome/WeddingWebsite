---
status: accepted
date: 2026-12-24
decision-makers: MoritzRohleder
---

# Build the container image with a multi-stage Dockerfile on Eclipse Temurin

## Context and Problem Statement

The backend and the built frontend are delivered as a single container image
([ADR-0002](0002-deliver-spring-boot-and-angular-as-single-image.md)). The image is built locally, in the CI and for
releases, and run by operators on their own server.

How is the image built, and which base image does it use?

## Decision Drivers

- The image is built from the repository alone, without tools installed on the machine of the developer or the
  operator except Docker.
- The image only contains what is needed at runtime and does not run as root
  ([Runtime Environment](../design/runtime.md#requirements-of-the-application)).
- Updates of the application should be small to download.
- The build should be understandable and changeable without knowledge of additional build tools.

## Considered Options

- Multi-stage Dockerfile on Eclipse Temurin
- Cloud Native Buildpacks via `spring-boot:build-image`
- Jib

## Decision Outcome

Chosen option: "Multi-stage Dockerfile on Eclipse Temurin", because it builds the frontend and the backend in one
place, only requires Docker and keeps every step of the build visible in one file.

The [`Dockerfile`](../../Dockerfile) in the root of the repository has three stages:

1. **Frontend:** builds the Angular application with Node.js (`node:26-slim`,
   [ADR-0019](0019-use-node-26-lts-for-frontend.md)).
2. **Backend:** copies the built frontend into the static resources and builds the Spring Boot jar with the Maven
   Wrapper (`eclipse-temurin:25-jdk`, [ADR-0017](0017-use-java-25-lts-for-backend.md)). The tests are not run, as
   they already run in the CI. The jar is extracted into the layers of Spring Boot.
3. **Runtime:** contains only the Java runtime (`eclipse-temurin:25-jre`) and the layers of the application, and runs
   the application as the system user `weddingwebsite`.

### Consequences

- Good, because the image contains neither Node.js, Maven, the JDK nor the source code.
- Good, because the dependencies and the application are separate layers, so an update usually only downloads the
  small layer of the application.
- Good, because the layers of the dependencies and the downloads of npm and Maven are cached, so a build without
  changes of the dependencies is fast.
- Bad, because the Dockerfile has to be maintained by hand, e.g. when the build of the frontend or the backend changes.
- Neutral, because the runtime image contains neither `curl` nor `wget`, so a health check of the container requires
  an additional tool. Docker Compose does not restart unhealthy containers, so no health check is defined for now.

### Confirmation

The CI builds the image for every pull request. Dependabot updates the base images within their major version.
Major versions of Node.js, Java and PostgreSQL are changed deliberately, as they are defined by ADRs or require a
migration of data.

## Pros and Cons of the Options

### Multi-stage Dockerfile on Eclipse Temurin

- Good, because frontend and backend are built in one place with the tools of their ecosystems.
- Good, because every step is visible and can be changed directly.
- Good, because Eclipse Temurin provides regularly updated images with a JDK and a JRE for every LTS version of Java.
- Bad, because good practices such as the order of the layers, the non-root user and the extraction of the jar have to
  be implemented by hand.

### Cloud Native Buildpacks via `spring-boot:build-image`

- Good, because Spring Boot creates an optimized image without a Dockerfile.
- Bad, because the frontend has to be built separately before, e.g. with an additional Maven plugin.
- Bad, because the build is less transparent and depends on the builder images of the buildpacks.

### Jib

- Good, because it creates the image without Docker and with optimized layers.
- Bad, because the frontend has to be built separately before.
- Bad, because it is an additional build tool with its own configuration.

## More Information

- The reference setup for operators is the [`compose.yaml`](../../compose.yaml) in the root of the repository, with
  the variables of [`.env.example`](../../.env.example). Local development uses
  [`backend/compose.yaml`](../../backend/compose.yaml) instead.
- The image is published to the GitHub Container Registry by the release workflow, which is added separately.
