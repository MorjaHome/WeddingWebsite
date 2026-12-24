# syntax=docker/dockerfile:1

# Stage 1: build the frontend
FROM node:26-slim AS frontend
WORKDIR /build/frontend
COPY frontend/package.json frontend/package-lock.json ./
RUN --mount=type=cache,target=/root/.npm npm ci
COPY frontend/ ./
RUN npm run build

# Stage 2: build the backend
FROM eclipse-temurin:25-jdk AS backend
WORKDIR /build/backend
COPY backend/ ./
COPY --from=frontend /build/frontend/dist/weddingwebsite/browser src/main/resources/static/
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B package -DskipTests
RUN cp target/weddingwebsite-*.jar application.jar \
    && java -Djarmode=tools -jar application.jar extract --layers --destination extracted

# Stage 3: runtime
FROM eclipse-temurin:25-jre
RUN groupadd --system weddingwebsite && useradd --system --gid weddingwebsite --no-create-home weddingwebsite
WORKDIR /app
COPY --from=backend /build/backend/extracted/dependencies/ ./
COPY --from=backend /build/backend/extracted/spring-boot-loader/ ./
COPY --from=backend /build/backend/extracted/snapshot-dependencies/ ./
COPY --from=backend /build/backend/extracted/application/ ./
USER weddingwebsite
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "application.jar"]
