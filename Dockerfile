FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY ./target/dockerComposeDemo-0.0.1-SNAPSHOT.jar ./spring-app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "spring-app.jar"]