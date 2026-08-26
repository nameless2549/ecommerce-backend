FROM eclipse-temurin:17-jdk-jammy AS build
COPY . /app
WORKDIR /app
RUN chmod +x gradlew
RUN ./gradlew build --no-daemon -x test

FROM eclipse-temurin:17-jdk-jammy
EXPOSE 8080
RUN mkdir /app
COPY --from=build /app/build/libs/*.jar /app/ecommerce-backend.jar
ENTRYPOINT ["java", "-jar", "/app/ecommerce-backend.jar"]
