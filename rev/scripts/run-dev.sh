#!/bin/bash

export SPRING_PROFILES_ACTIVE=dev

mkdir -p logs

./mvnw spring-boot:run > logs/app.log 2>&1 &
echo "Application is running in the background. Logs are being written to logs/app.log"