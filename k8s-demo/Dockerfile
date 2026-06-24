# Use Java 17 runtime image
FROM eclipse-temurin:17-jre

# Create application directory
WORKDIR /app

# Copy jar file into container
COPY target/*.jar k8sdemo.jar

# Expose application port
EXPOSE 8080

# Run application
ENTRYPOINT ["java", "-jar", "k8sdemo.jar"]