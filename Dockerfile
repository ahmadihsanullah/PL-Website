FROM eclipse-temurin:17-jdk
COPY target/plweb.jar plweb.jar
ENTRYPOINT ["java", "-jar", "/plweb.jar"]                            