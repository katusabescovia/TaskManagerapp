# Simple Task Manager - Technical Assessment

A full-stack task management application with a Spring Boot backend and Angular frontend, implementing JWT-based authentication and CRUD operations for tasks.

## Project Overview
- **Backend**: RESTful API with Spring Boot, H2 in-memory database, and Spring Security for JWT authentication.
- **Frontend**: Single-page Angular application with routing and authentication flow.
- **Features**: User registration/login, task creation, retrieval, update, and deletion, with ownership checks.

## Prerequisites
- **Java 25**
- **Maven**
- **Node.js and npm**
- **Git** (optional)
- **Postman** (optional for API testing)

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd taskmanager
(Replace <repository-url> with your Git URL, or use locally.)
2. Backend Setup
Install Dependencies
bash.\mvnw clean install


Configure
Edit src/main/resources/application.properties:
textspring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=password
jwt.secret=ThisIsAReallyLongAndSecureSecretKey123456!
jwt.expiration=86400000
logging.level.org.springframework.security=DEBUG



Run
bash.\mvnw spring-boot:run


API available at http://localhost:8080.
H2 console at http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb).


Frontend Setup
Install Dependencies
bash
cd taskmanager-frontend
npm install
ng serve --open
App available at http://localhost:4200.






4. Usage
API Testing (Postman)

Register: POST http://localhost:8080/auth/register with {"username": "testuser", "password": "password"}.
Login: POST http://localhost:8080/auth/login to get a JWT token.
CRUD:

POST http://localhost:8080/api/tasks with Authorization: Bearer <token> and {"title": "New Task", "status": "PENDING"}.
GET http://localhost:8080/api/tasks with Authorization: Bearer <token>.
GET http://localhost:8080/api/tasks/{id} with Authorization: Bearer <token>.
PUT http://localhost:8080/api/tasks/{id} with Authorization: Bearer <token> and updated body.
DELETE http://localhost:8080/api/tasks/{id} with Authorization: Bearer <token>.



Frontend

Visit http://localhost:4200.
Register and log in to access the dashboard.
Create, view, update, or delete tasks with real-time feedback.


Frontend:

Structure: Angular CLI with modules, components, and services.
Authentication: AuthService for login/register, HttpInterceptor for JWT, CanActivate guard for dashboard.
UI: Dashboard with task list, create/update forms, and delete functionality.



Notes

Run backend before frontend.
CORS configured for http://localhost:4200.
For production, use a persistent database and secure the JWT secr