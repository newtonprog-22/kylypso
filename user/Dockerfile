# Stage 1: Build the application
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom.xml and download dependencies first (layer caching)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy the entire project and build
COPY . .
RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copy the built JAR from the first stage
COPY --from=build /app/target/*.jar app.jar

# Expose the port (change to match your app's server.port)
#EXPOSE 8004

# Use profile (e.g., prod) at runtime
ENTRYPOINT ["java","-jar","app.jar","--spring.profiles.active=prod"]





#FROM openjdk:17-jdk-slim
#WORKDIR /app
#COPY target/*.jar app.jar
#ENV SPRING_PROFILES_ACTIVE=prod
#EXPOSE 8080
#ENTRYPOINT ["java", "-jar", "app.jar"]