FROM gradle:8.8-jdk21 AS builder
LABEL authors="santiagogarrote"

WORKDIR /app
COPY . /app
#COPY build.gradle /app/
#COPY settings.gradle /app/
#COPY gradle /app/gradle
#COPY src /app/src

EXPOSE 8080

ENTRYPOINT ["gradle", "bootRun", "--no-daemon"]