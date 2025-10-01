FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace

COPY ../../pom.xml .
COPY ../../gateway-service/pom.xml gateway-service/pom.xml
COPY ../../order-service/pom.xml order-service/pom.xml
COPY ../../carrier-service/pom.xml carrier-service/pom.xml
COPY ../../notification-service/pom.xml notification-service/pom.xml
COPY ./pom.xml eureka-server/pom.xml
COPY ./src eureka-server/src

RUN mvn -q -DskipTests package -pl eureka-server -am

FROM eclipse-temurin:17-jre-jammy as runtime
WORKDIR /app
COPY --from=build /workspace/eureka-server/target/eureka-server-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java","-jar","/app/app.jar"]