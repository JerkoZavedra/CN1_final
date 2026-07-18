FROM eclipse-temurin:17-jdk AS buildstage

RUN apt-get update && apt-get install -y maven

WORKDIR /app

COPY pom.xml .
COPY src /app/src


RUN mvn clean package

FROM eclipse-temurin:17-jdk

COPY --from=buildstage /app/target/bff-0.0.1-SNAPSHOT.jar /app/bff.jar

ENV SPRING_PROFILES_ACTIVE=docker

EXPOSE 8085

ENTRYPOINT [ "java", "-jar","/app/bff.jar" ]

