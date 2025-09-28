# Etapa 1: construir la aplicación con Maven + JDK 21
FROM maven:3.9.9-amazoncorretto-21 AS build
WORKDIR /app

# Copiar pom y dependencias para cachear capas
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar código fuente y compilar
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: ejecutar la aplicación
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]