FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY core/ ./core/
RUN mvn -f core/pom.xml clean install

COPY auth/pom.xml ./auth/
COPY auth/src ./auth/src
RUN mvn -f auth/pom.xml clean package -DskipTests


FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/auth/target/auth-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005", "-jar", "app.jar"]