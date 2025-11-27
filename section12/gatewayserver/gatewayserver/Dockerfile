#Start with a base image containing Java runtime
FROM eclipse-temurin:21-jdk-alpine

RUN apk add --no-cache curl

#Information around who maintains the image
LABEL "org.opencontainers.image.authors"="maram.com"
# Add the application's jar to the image
COPY target/getwayserver-0.0.1-SNAPSHOT.jar getwayserver-0.0.1-SNAPSHOT.jar
# execute the application
ENTRYPOINT ["java", "-jar", "getwayserver-0.0.1-SNAPSHOT.jar"]
