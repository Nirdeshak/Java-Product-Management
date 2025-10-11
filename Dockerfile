# # Use OpenJDK 21
# FROM openjdk:21-jdk-slim

# WORKDIR /app
# COPY target/*.jar app.jar
# EXPOSE 8080
# ENTRYPOINT ["java", "-jar", "app.jar"]

# FROM openjdk:17-jdk-alpine
# VOLUME /tmp
# COPY target/ProductManagement-0.0.1-SNAPSHOT.jar app.jar
# ENTRYPOINT ["java", "-jar", "/app.jar"]


# # Stage 1: Build the Spring Boot application
# FROM maven:3.9.4-eclipse-temurin-17 AS build
# WORKDIR /app

# # Copy pom.xml and source code
# COPY pom.xml .
# COPY src ./src

# # Build the project and create the jar
# RUN mvn clean package -DskipTests

# # Stage 2: Create a lightweight image with the jar
# FROM eclipse-temurin:17-jre
# WORKDIR /app

# # Copy jar from build stage
# COPY --from=build /app/target/*.jar app.jar

# # Expose port
# EXPOSE 8080

# # Run the application
# ENTRYPOINT ["java","-jar","app.jar"]



# Stage 1: Build
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Lightweight image
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
