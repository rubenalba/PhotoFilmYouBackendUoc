# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app

# Genera el jar de la aplicación
RUN mvn mvn -f catalog/ clean package -Dmaven.test.skip

# Copia el archivo JAR de la aplicación a la imagen
COPY target/catalog-0.0.1-SNAPSHOT.jar /app/catalog.jar

# Expone el puerto en el que se ejecutará la aplicación
#EXPOSE 8080

# Comando para iniciar la aplicación
CMD ["java", "-jar", "catalog.jar"]
