
FROM openjdk:21-jdk-slim
WORKDIR /app


RUN apt-get update && apt-get install -y maven


COPY pom.xml .
COPY src ./src


RUN mvn clean package -DskipTests && ls -la target/


EXPOSE 8080
CMD ["sh", "-c", "java -jar target/*.jar"]