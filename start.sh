#!/bin/bash

# This script builds and runs the Order Management API

echo "--- Building the project with Maven... ---"
./mvnw clean package

echo "--- Starting the application... ---"
java -jar target/*.jar