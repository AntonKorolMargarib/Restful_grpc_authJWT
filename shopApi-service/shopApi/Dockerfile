FROM openjdk:17

LABEL authors="margarib"

WORKDIR /app

COPY build/libs/shop-api.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]