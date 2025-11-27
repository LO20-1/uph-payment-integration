# 1. build
FROM uph-payment-integration-base-image AS build 

# 2. Create Custome JRE (reduce attack surface, remove unnecessary packages)
FROM harbor-internal.val.id/dockerhub/library/eclipse-temurin:17-alpine AS jre
# FROM eclipse-temurin:17-alpine AS jre

ENV APP_FILE payment-service-0.0.1-SNAPSHOT.jar
ENV APP_HOME /app
WORKDIR $APP_HOME

COPY --from=build payment-service/target/$APP_FILE app.jar
RUN jar xf /app/app.jar
RUN jdeps --ignore-missing-deps -q  \
    --recursive  \
    --multi-release 17  \
    --print-module-deps  \
    --class-path 'BOOT-INF/lib/*'  \
    /app/app.jar > deps.info
RUN jlink \
    --add-modules $(cat /app/deps.info),jdk.crypto.ec,jdk.crypto.cryptoki,jdk.zipfs \
    --strip-debug \
    --compress 2 \
    --no-header-files \
    --no-man-pages \
    --output /custom-jre


# 3. Copy custom JRE & Elastic / otel Jar
FROM harbor-internal.val.id/dockerhub/library/alpine:3.20 AS app
# FROM alpine:3.20 AS app

WORKDIR /

EXPOSE 8080
ENV JAVA_HOME /user/java/jdk17
ENV PATH $JAVA_HOME/bin:$PATH
ENV APP_FILE payment-service-0.0.1-SNAPSHOT.jar

RUN apk update && \
    apk upgrade --no-cache libcrypto3 libssl3 && \
    rm -rf /var/cache/apk/*

RUN apk add --no-cache curl

COPY --from=docker.elastic.co/observability/apm-agent-java:latest /usr/agent/elastic-apm-agent.jar /elastic-apm-agent.jar

COPY --from=jre /custom-jre $JAVA_HOME
COPY --from=build /payment-service/target/$APP_FILE /app.jar
COPY --from=build /payment-service/target/opentelemetry-javaagent.jar opentelemetry-javaagent.jar


ENTRYPOINT java \
    -javaagent:/opentelemetry-javaagent.jar \
    -jar /app.jar
