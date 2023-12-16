# Dockerfile 5 stages: build -> run-mvn -> test -> test-export -> production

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

# Stage: spring-run
FROM build as run-mvn

# Levanta la aplicacion
CMD ["mvn", "spring-boot:run"]

# Stage: test
FROM build as test

# Ejecuta los tests
RUN mvn verify -DfailIfNoTests=false

# Stage: test-export    (exporta los test reports obtenidos)
FROM scratch as test-export
COPY --from=test /app/notification/target/site/jacoco/jacoco.xml ./target/site/jacoco-it/
COPY --from=test /app/notification/target/site/jacoco/*.html ./target/site/jacoco-it/
COPY --from=test /app/notification/target/surefire-reports/*.xml ./target/surefire-reports/
COPY --from=test /app/notification/target/failsafe-reports/*.xml ./target/failsafe-reports/

# Stage: production / run
FROM eclipse-temurin:17-jre-jammy as production

# Expone el puerto en el que se ejecutará la aplicación
# EXPOSE 8080

# Copia el jar del estado build
COPY --from=build /app/notification/target/*.jar notification.jar

# Comando para acceder a la aplicación
ENTRYPOINT ["java", "-jar", "notification.jar"]
