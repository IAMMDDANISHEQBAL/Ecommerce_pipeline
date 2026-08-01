FROM eclipse-temurin:22-jre
COPY target/EcoomercePipelineProject-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]