FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
RUN mkdir -p /data
COPY --from=build /workspace/target/angaar-studio-1.0.0.jar /app/app.jar
COPY start.sh /app/start.sh
RUN chmod +x /app/start.sh
ENV APP_DATA_DIR=/data
EXPOSE 8080
ENTRYPOINT ["/app/start.sh"]
