# Dockerfile 3 stages: build -> test -> production

# Stage: build
# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11 as build

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app/notification

COPY pom.xml ./

# Descargar dependencias
RUN mvn -B dependency:resolve

# Copia el archivo JAR de la aplicación a la imagen
COPY ./src ./src

# Compilación sin tests
RUN mvn clean package -Dmaven.test.skip

# Stage: test
FROM build as test

# Ejecuta los tests
RUN mvn clean verify -Dtest=edu.uoc.epcsd.notification.integrationTests.** -DfailIfNoTests=false

# Stage: production / run
FROM eclipse-temurin:17-jre-jammy as production
# Expone el puerto en el que se ejecutará la aplicación
# EXPOSE 8080

# Copia el jar del estado build
COPY --from=build /app/notification/*.jar /notification.jar

# Comando para iniciar la aplicación
ENTRYPOINT ["java", "-jar", "notification.jar"]
