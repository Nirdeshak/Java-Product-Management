# # Use OpenJDK 21
# FROM openjdk:21-jdk-slim

# WORKDIR /app
# COPY target/*.jar app.jar
# EXPOSE 8080
# ENTRYPOINT ["java", "-jar", "app.jar"]

FROM openjdk:17-jdk-alpine
VOLUME /tmp
COPY target/ProductManagement-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
