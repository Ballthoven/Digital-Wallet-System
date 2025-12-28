FROM eclipse-temurin:17-jdk-alpine

LABEL maintainer="ballthoven"
LABEL version="1.0"
LABEL description="Digital Wallet System Backend"

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]