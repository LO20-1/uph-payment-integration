
FROM harbor-internal.val.id/dockerhub/library/maven:3.9.2-amazoncorretto-17 AS build
# FROM maven:3.8.3-openjdk-17-slim AS build
WORKDIR /
COPY . .
RUN mvn dependency:resolve
RUN mvn clean package -B -DskipTests