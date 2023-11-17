# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia el archivo JAR de la aplicación a la imagen
COPY target/catalog-0.0.1-SNAPSHOT.jar /app/catalog.jar

# Comando para iniciar la aplicación
CMD ["java", "-jar", "catalog.jar"]
