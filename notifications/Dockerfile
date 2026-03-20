FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY core/ ./core/
RUN mvn -f core/pom.xml clean install

COPY notifications/pom.xml ./notifications/
COPY notifications/src ./notifications/src
RUN mvn -f notifications/pom.xml clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/notifications/target/notifications-service-1.0.0-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005", "-jar", "app.jar"]