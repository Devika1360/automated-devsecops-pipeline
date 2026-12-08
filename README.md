# Automated DevSecOps CI/CD Pipeline

An automated CI/CD pipeline for a Java Spring Boot application, integrating containerization, automated testing, and security scanning.

## Project Overview

This project demonstrates how DevSecOps practices can be integrated into a software delivery workflow to automate building, testing, securing, and deploying an application.

## Technology Stack

- **Backend:** Java 21, Spring Boot
- **Build Tool:** Maven
- **Containerization:** Docker
- **Version Control:** Git and GitHub
- **CI/CD:** GitHub Actions (planned)
- **Security Scanning:** Trivy and dependency scanning (planned)
- **Cloud Platform:** AWS (planned)

## Current Features

- REST API endpoints
- Application health check
- Spring Boot Actuator integration
- Unit tests
- Maven build automation
- Docker image creation and container execution

## API Endpoints

| Endpoint | Description |
|---|---|
| `/health` | Returns application health status |
| `/api/message` | Returns a welcome message |
| `/actuator/health` | Spring Boot health information |

## Run Locally

Clone the repository:

```bash
git clone https://github.com/Devika1360/automated-devsecops-pipeline.git
cd automated-devsecops-pipeline
```

Build the application:

```bash
./mvnw clean package
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean package
```

Run using Docker:

```bash
docker build -t devsecops-app:v1 .
docker run -p 8080:8080 devsecops-app:v1
```

The application will be available at:

`http://localhost:8080`


## Author

Devika Gadge
