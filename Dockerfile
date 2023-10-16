FROM registry.redhat.io/fuse7/fuse-java-openshift
EXPOSE 8081
EXPOSE 8443
ARG JAR_FILE=target/*.jar

USER root

# COPY client.truststore.jks /etc/ssl/client.truststore.jks
COPY ${JAR_FILE} /deployments/kafka-consumer.jar

RUN cp kafka-consumer.jar /deployments

USER 1001

ENTRYPOINT ["java","-jar","/deployments/kafka-consumer.jar"]
