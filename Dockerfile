FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/StudentManagementAppSpring.war StudentManagementAppSpring.war
EXPOSE 8082
ENTRYPOINT ["java", "-jar","/app/StudentManagementAppSpring.war"]
 