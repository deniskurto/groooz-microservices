# Сборка carrier-service используя multi-stage, аналогично другим сервисам
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace

COPY ../../pom.xml .
COPY ../../gateway-service/pom.xml gateway-service/pom.xml
COPY ../../eureka-server/pom.xml eureka-server/pom.xml
COPY ../../order-service/pom.xml order-service/pom.xml
COPY ../../notification-service/pom.xml notification-service/pom.xml
COPY ./pom.xml carrier-service/pom.xml
COPY ./src carrier-service/src

RUN mvn -q -DskipTests package -pl carrier-service -am

FROM eclipse-temurin:17-jre-jammy as runtime
WORKDIR /app
COPY --from=build /workspace/carrier-service/target/carrier-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java","-jar","/app/app.jar"]