# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11

# Copia el archivo JAR de la aplicación a la imagen
COPY catalog/target/*.jar /app/catalog/catalog-0.0.0.jar

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app/catalog/

# Expone el puerto en el que se ejecutará la aplicación
#EXPOSE 8080

# Comando para iniciar la aplicación
ENTRYPOINT ["java", "-jar", "catalog-0.0.0.jar"]
