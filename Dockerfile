FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY /target/database-demo-0.0.1-SNAPSHOT.jar /app/database-demo.jar

EXPOSE 8080

CMD ["java", "-jar", "database-demo.jar"]