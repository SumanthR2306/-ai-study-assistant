# AI Study Assistant

A complete Java 21 and Spring Boot 3 study assistant project with student registration, login, dashboard, notes, subject-wise filtering, quiz generation, AI-style study suggestions, progress tracking, and profile management.

## Tech Stack

- Java 21
- Spring Boot 3
- Spring Data JPA
- MySQL
- Thymeleaf HTML templates
- CSS
- Maven

## Project Structure

```text
ai-study-assistant/
├── src/main/java/com/studyassistant
│   ├── config
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   └── AiStudyAssistantApplication.java
├── src/main/resources
│   ├── templates
│   ├── static/css
│   └── application.properties
├── pom.xml
└── README.md
```

## Database Setup

Create a MySQL user/database or let the application create the database:

```sql
CREATE DATABASE ai_study_assistant;
```

Update `src/main/resources/application.properties` or pass environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/ai_study_assistant?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=root
DB_PASSWORD=
```

## Run

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

## Features

- Student registration and login
- Dashboard summaries
- Notes management
- Subject-wise note filtering
- Quiz generation from notes
- AI-style study suggestions based on notes, goals, and progress
- Study progress tracking
- Profile management

## Note

This project uses simple session-based authentication for clarity. For production, add Spring Security password hashing and role-based authorization.
