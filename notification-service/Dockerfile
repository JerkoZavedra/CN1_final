FROM eclipse-temurin:21-jdk AS buildstage

RUN apt-get update && apt-get install -y maven

WORKDIR /app

COPY pom.xml .
COPY src /app/src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk

COPY --from=buildstage /app/target/notification-service-0.0.1-SNAPSHOT.jar /app/app.jar

ENV SPRING_PROFILES_ACTIVE=docker

EXPOSE 8084

ENTRYPOINT [ "java", "-jar", "/app/app.jar" ]
