# Dockerfile 3 stages: build -> test -> production

# Stage: build
# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11 as build

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app/user

COPY pom.xml ./

# Descargar dependencias
RUN mvn -B dependency:resolve

# Copia el archivo JAR de la aplicación a la imagen
COPY ./src ./src

# Compilación sin tests
RUN mvn package -Dmaven.test.skip

# Stage: test
FROM build as test

# Ejecuta los tests
RUN mvn verify -Dtest=edu.uoc.epcsd.user.integrationTests.** -DfailIfNoTests=false -Pcoverage

# Stage: production / run
FROM eclipse-temurin:17-jre-jammy as production
# Expone el puerto en el que se ejecutará la aplicación
# EXPOSE 8080

# Copia el jar del estado build
COPY --from=build /app/user/target/*.jar /user.jar

# Comando para iniciar la aplicación
ENTRYPOINT ["java", "-jar", "user.jar"]
