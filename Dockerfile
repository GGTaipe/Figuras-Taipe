# Usa el jar que ya generó y probó "mvn clean verify"
FROM eclipse-temurin:17-jre

WORKDIR /app
COPY target/*.jar app.jar

# No ejecutar como root
RUN useradd --system --no-create-home spring
USER spring

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
