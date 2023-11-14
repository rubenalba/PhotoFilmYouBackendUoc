# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia el archivo JAR de la aplicación a la imagen
COPY catalog/target/*.jar /app/*.jar

# Expone el puerto en el que se ejecutará la aplicación
#EXPOSE 8080

# Comando para iniciar la aplicación
CMD ["java", "-jar", "catalog-0.0.0.jar"]
