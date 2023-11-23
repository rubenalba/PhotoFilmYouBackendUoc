# Dockerfile 3 stages: build -> test -> production

# Stage: build
# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11 as build

# Argumentos a recibir del comando docker build (--build-arg)
ARG IMAGE_TAG

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app/catalog

COPY pom.xml ./

# Descargar dependencias
RUN mvn -B dependency:resolve

# Copia el archivo JAR de la aplicación a la imagen
COPY ./src ./src

RUN mvn clean package -Dmaven.test.skip
# COPY target/*.jar /app/catalog/catalog.jar

# Stage: test
FROM build as test

# Ejecuta los tests
RUN mvn clean -Dtest=edu.uoc.epcsd.catalog.integrationTests.** test

# Stage: production / run
FROM eclipse-temurin:17-jre-jammy as production
# Expone el puerto en el que se ejecutará la aplicación
# EXPOSE 8080

# Copia el jar del estado build
COPY --from=build /app/catalog/target/*.jar /catalog.jar

# Comando para iniciar la aplicación
ENTRYPOINT ["java", "-jar", "catalog.jar"]
