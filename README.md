# Food Ordering System (Monorepo)

## Overview
Minimal demo of Menu and Order microservices (Spring Boot) with Kafka messaging, Docker, and GitHub Actions CI/CD.

## Services
- menu-service (port 8081)
- order-service (port 8082)

## Local run (docker-compose)
1. Build and run:
   ```
   docker-compose up --build
   ```
2. Test endpoints:
   - GET http://localhost:8081/items/i-100
   - POST http://localhost:8082/orders

## CI/CD
Push to main branch triggers GitHub Actions to build and push Docker images to Docker Hub. Add secrets: DOCKERHUB_USERNAME, DOCKERHUB_TOKEN.
