# Usa una imagen base de Java con maven
FROM adoptopenjdk/maven-openjdk11

WORKDIR /app

#Copia el código del proyecto
COPY . /app

#genera el jar
RUN mvn clean package -DskipTests

#levanta la aplicacion
CMD ["mvn", "spring-boot:run"]
