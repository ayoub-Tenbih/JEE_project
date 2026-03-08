# Build stage: Maven + JDK 21
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app

# Copy Maven config and download dependencies (cached unless pom changes)
COPY pom.xml .
RUN apk add --no-cache maven && \
    mvn dependency:go-offline -B -q || true

# Copy source and build WAR
COPY src ./src
RUN mvn clean package -DskipTests -B -q && \
    cp target/forum-app.war /app/forum-app.war

# Runtime stage: Tomcat 10.1 + JDK 21 (official image)
FROM tomcat:10.1-jdk21-temurin-jammy
LABEL maintainer="EduForum"

# Remove default webapps and add our WAR as ROOT (app served at /)
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy built WAR as ROOT so the app is at the root URL
COPY --from=builder /app/forum-app.war /usr/local/tomcat/webapps/ROOT.war

# Entrypoint: set Tomcat port from Railway PORT at runtime
COPY railway-start.sh /usr/local/tomcat/bin/railway-start.sh
RUN chmod +x /usr/local/tomcat/bin/railway-start.sh

# Create writable directory for SQLite (Railway volume typically mounts at /data)
RUN mkdir -p /data && chmod 777 /data

# Production: use /data/forum.db so a Railway volume mounted at /data persists the DB
ENV FORUM_DB_PATH=/data/forum.db
ENV CATALINA_OPTS="-Djava.security.egd=file:/dev/./urandom"

EXPOSE 8080

CMD ["/usr/local/tomcat/bin/railway-start.sh"]
