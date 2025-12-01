# /auth-service/Dockerfile

FROM openjdk:17

LABEL authors="margarib"

WORKDIR /app

# Копируем только собранный jar-файл
COPY build/libs/auth-service.jar app.jar

# gRPC порт
EXPOSE 9090
# HTTP порт для Actuator
EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]