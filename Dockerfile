# Stage 1: Build the Spring Boot application inside Docker
FROM maven:3.9.9-eclipse-temurin-17 AS builder
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the packaged application on a smaller JRE image or Distroless image
#FROM eclipse-temurin:17-jre
FROM gcr.io/distroless/java17-debian13
WORKDIR /app
COPY --from=builder /workspace/target/christmas-cafe-1.0.0.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
