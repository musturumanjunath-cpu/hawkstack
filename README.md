# Hawkstack Backend API

## Tech Stack
- Java 17
- Spring Boot
- Spring Security
- Hibernate / JPA
- MySQL
- JWT Authentication

## Setup

### 1. Create Database
```sql
CREATE DATABASE hawkstack_db;
```

### 2. Configure MySQL
Update:
src/main/resources/application.properties

### 3. Run Project
```bash
mvn clean install
mvn spring-boot:run
```

## API Endpoints

### Authentication
POST /api/auth/register
POST /api/auth/login

### Details APIs (JWT Required)
POST /api/details
GET /api/details
PUT /api/details/{id}
DELETE /api/details/{id}

## JWT Usage
Authorization:
Bearer YOUR_TOKEN