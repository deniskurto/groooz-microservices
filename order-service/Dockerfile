# Используем официальный образ Maven для сборки приложения
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace

# Копируем файлы проекта
COPY ../../pom.xml .
COPY ../../gateway-service/pom.xml gateway-service/pom.xml
COPY ../../eureka-server/pom.xml eureka-server/pom.xml
COPY ../../carrier-service/pom.xml carrier-service/pom.xml
COPY ../../notification-service/pom.xml notification-service/pom.xml
COPY ./pom.xml order-service/pom.xml
COPY ./src order-service/src

# Собираем только модуль order-service вместе с зависимостями (-am)
RUN mvn -q -DskipTests package -pl order-service -am

FROM eclipse-temurin:17-jre-jammy as runtime
WORKDIR /app

# Копируем собранный jar из стадии build
COPY --from=build /workspace/order-service/target/order-service-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]