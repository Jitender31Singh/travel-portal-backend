# Stage 1: Build the Spring Boot Application using Gradle and JDK 17
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app

# Copy Gradle wrapper and project configuration files first to leverage layer caching
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .

# Grant executable permissions to the gradlew wrapper
RUN chmod +x gradlew

# Copy application source code and compile the executable JAR file
COPY src src
RUN ./gradlew build -x test --no-daemon

# Stage 2: Create a lightweight production runtime image using JRE Alpine
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the compiled JAR file from the Stage 1 builder
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose standard Spring Boot HTTP port
EXPOSE 8080

# Execute the application
ENTRYPOINT ["java", "-jar", "app.jar"]
