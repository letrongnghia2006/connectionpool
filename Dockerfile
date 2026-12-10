# Stage 1: Build bằng Maven + Java 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Chạy bằng Tomcat 11 + Java 21
FROM tomcat:11.0-jdk21-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/ROOT /usr/local/tomcat/webapps/ROOT

EXPOSE 8080
CMD ["sh", "-c", "sed -i \"s|port=\\\"8080\\\"|port=\\\"${PORT:-8080}\\\"|\" /usr/local/tomcat/conf/server.xml && sed -i \"s|__DB_URL__|${DB_URL}|g; s|__DB_USER__|${DB_USER}|g; s|__DB_PASSWORD__|${DB_PASSWORD}|g\" /usr/local/tomcat/webapps/ROOT/META-INF/context.xml && catalina.sh run"]