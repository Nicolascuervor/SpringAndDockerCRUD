# Usar una imagen base de Java [cite: 95]
FROM eclipse-temurin:23-jdk

# Establecer el directorio de trabajo en el contenedor [cite: 96]
WORKDIR /app

# Copiar el archivo JAR de la aplicación al contenedor [cite: 98]
# Nota: Usamos un comodín *.jar para asegurar que copie el que genere Maven
COPY target/*.jar app.jar

# Exponer el puerto en el que la aplicación escuchará [cite: 99]
EXPOSE 8090

# Comando para ejecutar la aplicación Java [cite: 101]
CMD ["java", "-jar", "app.jar"]