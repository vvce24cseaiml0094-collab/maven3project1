FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/maven3project1-1.0-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]
