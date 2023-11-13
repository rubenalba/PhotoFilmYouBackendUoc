# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app

# Genera el jar de la aplicación
RUN mvn clean install

# Copia el archivo JAR de la aplicación a la imagen
COPY target/notification-0.0.1-SNAPSHOT.jar /app/notification.jar

# Expone el puerto en el que se ejecutará la aplicación
#EXPOSE 8080

# Comando para iniciar la aplicación
CMD ["java", "-jar", "notification.jar"]
