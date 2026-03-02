# Stage 1: Build WAR with Maven
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /build

# Copy Maven wrapper and pom
COPY .mvn .mvn
COPY mvnw .
COPY pom.xml .

# Fix line endings for Unix (Windows repo may have CRLF) and download dependencies
RUN sed -i 's/\r$//' mvnw 2>/dev/null || true && chmod +x mvnw && ./mvnw dependency:go-offline -B -q

# Copy source and build WAR (skip tests for faster deploy)
COPY src src
RUN ./mvnw package -DskipTests -B -q && \
    mv target/forum-app.war target/app.war

# Stage 2: Tomcat 10 (Jakarta EE 10) + deploy WAR
FROM tomcat:10.1-jdk21-temurin-jammy
WORKDIR /usr/local/tomcat

# Remove default webapps
RUN rm -rf webapps/*

# Deploy our WAR as ROOT so app is served at /
COPY --from=builder /build/target/app.war webapps/ROOT.war

# Entrypoint: configure Tomcat to listen on $PORT (Railway injects PORT)
COPY docker-entrypoint.sh /usr/local/bin/start.sh
RUN sed -i 's/\r$//' /usr/local/bin/start.sh && chmod +x /usr/local/bin/start.sh

# Create directory for SQLite DB (use volume on Railway for persistence)
RUN mkdir -p /data

ENV FORUM_DB_PATH=/data/forum.db
EXPOSE 8080

ENTRYPOINT ["/usr/local/bin/start.sh"]
