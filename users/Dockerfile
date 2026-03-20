FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY core/ ./core/
RUN mvn -f core/pom.xml clean install

COPY users/pom.xml ./users/
COPY users/src ./users/src
RUN mvn -f users/pom.xml clean package -DskipTests


FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/users/target/users-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005", "-jar", "app.jar"]