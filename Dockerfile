# Use a lightweight JRE 21 base image
FROM eclipse-temurin:21-jre-focal

# Create application directory
WORKDIR /app

# Copy fat jar produced by Maven build
COPY target/productservice-0.0.1-SNAPSHOT.jar app.jar

# Expose HTTP port
EXPOSE 8080

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
