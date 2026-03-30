# Use a lightweight Java Runtime Environment (JRE) image with Java 17
# This image is based on Ubuntu Jammy (22.04)
FROM eclipse-temurin:17-jre-jammy

# Set the working directory inside the container to /app
# All subsequent commands will run from this directory
WORKDIR /app

# Copy the built JAR file from your local machine (target folder)
# The wildcard (*) allows flexibility for versioned JAR names
# Rename it to app.jar inside the container
COPY target/SmartInventoryAndOrderManagementSystem-*.jar app.jar

# Inform Docker that the container will use port 8080 at runtime
# (Spring Boot default port)
EXPOSE 8080

# Command to run when the container starts
# Executes the Spring Boot application using Java
ENTRYPOINT ["java", "-jar", "app.jar"]