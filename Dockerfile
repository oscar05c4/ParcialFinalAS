# 1. Etapa de Construcción (Build Stage)
FROM eclipse-temurin:17-jdk-alpine AS build

WORKDIR /app
# Copia los archivos necesarios para la construcción
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
RUN ./mvnw dependency:go-offline

# Copia el código fuente completo
COPY src src

# Construye el JAR ejecutable
RUN ./mvnw package -DskipTests

# 2. Etapa de Ejecución (Run Stage)
FROM eclipse-temurin:17-jre-alpine

# Copia el JAR generado en la etapa de construcción
COPY --from=build /app/target/*.jar app.jar

# Define el punto de entrada
ENTRYPOINT ["java", "-jar", "/app.jar"]

# Puerto de la aplicación
EXPOSE 8080