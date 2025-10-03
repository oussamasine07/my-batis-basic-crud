FROM eclipse-temurin:21-jdk-alpine

COPY target/MyBatisCRUD-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]