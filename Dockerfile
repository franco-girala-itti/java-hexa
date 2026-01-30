FROM maven:3-amazoncorretto-21 as builder

COPY ./pom.xml ./pom.xml

COPY src ./src/

COPY openapi.yml openapi.yml

RUN mvn clean package -Dmaven.test.skip=true

FROM amazoncorretto:21-alpine

COPY --from=builder target/hexagonal-template.jar hexagonal-template.jar

ENV NEW_RELIC_AGENT_VERSION=8.9.1

ADD https://download.newrelic.com/newrelic/java-agent/newrelic-agent/$NEW_RELIC_AGENT_VERSION/newrelic-agent-$NEW_RELIC_AGENT_VERSION.jar newrelic.jar
ADD newrelic.yml .

EXPOSE 8080 9090

ENTRYPOINT ["java", \
    "-javaagent:/newrelic.jar", \
    "-jar", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:9090","/hexagonal-template.jar"]