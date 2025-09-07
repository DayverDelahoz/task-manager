# Dockerfile
FROM openjdk:17-jdk-slim

WORKDIR /app

# Install netcat for wait script
RUN apt-get update && apt-get install -y netcat-openbsd && rm -rf /var/lib/apt/lists/*

# Copy wait script
COPY wait-for-mongo.sh /wait-for-mongo.sh
RUN chmod +x /wait-for-mongo.sh

# Copy jar
COPY target/task-manager-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["/wait-for-mongo.sh", "mongodb", "27017", "--", "java", "-jar", "app.jar"]