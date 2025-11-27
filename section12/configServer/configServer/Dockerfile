#Start with a base image containing Java runtime
FROM eclipse-temurin:21-jdk-alpine
RUN apk add --no-cache curl

#Information around who maintains the image
LABEL "org.opencontainers.image.authors"="maram.com"
# Add the application's jar to the image
COPY target/configServer-0.0.1-SNAPSHOT.jar configServer-0.0.1-SNAPSHOT.jar
# execute the application
ENTRYPOINT ["java", "-jar", "configServer-0.0.1-SNAPSHOT.jar"]
