#Box 1
FROM eclipse-temurin:25.0.5.1_2-jdk-noble AS build
WORKDIR /app
COPY . .
RUN ["./gradlew", ":core-api:bootJar"]

#Box2 
FROM eclipse-temurin:25.0.5.1_2-jre-noble
WORKDIR /app
RUN ["useradd", "--system", "appuser"]
USER appuser
COPY --from=build /app/core-api/build/libs/core-api.jar /app
ENTRYPOINT ["java", "-jar","core-api.jar"]