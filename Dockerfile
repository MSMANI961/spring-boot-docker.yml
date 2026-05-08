FROM eclipse-temurin:17

WORKDIR /com.student

COPY target/*.jar com.student.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "com.student.jar"]