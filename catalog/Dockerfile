# Usa una imagen base de Java
FROM adoptopenjdk/maven-openjdk11

# Argumentos a recibir del comando docker build (--build-arg)
# ARG JAR_FILE
ARG IMAGE_TAG
# Copia el archivo JAR de la aplicación a la imagen
#COPY ${JAR_FILE} /app/catalog/${IMAGE_TAG}.jar
COPY catalog/target/*.jar /app/catalog/${IMAGE_TAG}.jar
# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app/catalog/

# Expone el puerto en el que se ejecutará la aplicación
#EXPOSE 8080

# Comando para iniciar la aplicación
ENTRYPOINT ["java", "-jar"]
