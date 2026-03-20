FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY messages/pom.xml ./messages/
COPY messages/src ./messages/src
RUN mvn -f messages/pom.xml clean package -DskipTests


FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/messages/target/messages-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005", "-jar", "app.jar"]