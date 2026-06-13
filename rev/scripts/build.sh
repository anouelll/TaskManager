#!/bin/bash

start=$(date +%s)

echo "Building the project..."

if java -version > /dev/null 2>&1;
then
    echo "Java is installed."
else
    echo "Java is not installed. Please install Java to proceed."
    exit 1
fi

if ./mvnw clean package -DskipTests
then
    echo "BUILD OK"
else
    echo "BUILD FAILED"
    exit 1
fi
end=$(date +%s)
duration=$((end - start))
echo "Project built in $duration seconds."