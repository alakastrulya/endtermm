FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY target/mid-0.0.1-SNAPSHOT app.jar
ENTRYPOINT ["java", "-jar","app.jar"]