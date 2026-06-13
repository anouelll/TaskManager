#!/bin/bash

URL="http://localhost:8088/actuator/health"

STATUS=$(curl -s "$URL" | jq -r '.status')

if [ "$STATUS" = "UP" ]; then
  echo "Application is UP"
  exit 0
else
  echo "Application is DOWN"
  exit 1
fi
