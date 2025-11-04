FROM openjdk:17-alpine
EXPOSE 8080
WORKDIR /usr/src
ADD target/spring-crud.jar /usr/src/spring-crud.jar
ENTRYPOINT ["java", "-jar", "/usr/src/spring-crud.jar"]



