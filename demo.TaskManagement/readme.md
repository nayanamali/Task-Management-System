# Task Management System

A secure Task Management System built using **Spring Boot**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, **MySQL**, and **HTML/CSS/JavaScript**. The application allows users to register, log in, and manage tasks with authentication and authorization.

---

## Features

- User Registration
- User Login with JWT Authentication
- Secure REST APIs using Spring Security
- Create Task
- View All Tasks
- View Task by ID
- Update Task
- Delete Task
- Dashboard displaying:
  - Total Tasks
  - Pending Tasks
  - In Progress Tasks
  - Completed Tasks
- Password Encryption using BCrypt
- MySQL Database Integration

---

## Technologies Used

### Backend

- Java 17+
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT (JSON Web Token)
- Maven

### Database

- MySQL

### Frontend

- HTML5
- CSS3
- JavaScript

---

## Project Structure

```
src
│
├── controller
│   ├── AuthController
│   ├── TaskController
│
├── entity
│   ├── User
│   ├── Task
│   ├── Role
│   ├── Priority
│   └── Status
│
├── repository
│   ├── UserRepository
│   └── TaskRepository
│
├── service
│   ├── UserService
│   └── TaskService
│
├── security
│   ├── JwtFilter
│   ├── JwtUtil
│   └── SecurityConfig
│
└── resources
    ├── static
    │   ├── login.html
    │   ├── task_dashboard.html
    │   ├── style.css
    │   └── script.js
    └── application.properties
```

---

## Authentication Flow

1. User registers using `/auth/register`
2. Password is encrypted using BCrypt.
3. User logs in using `/auth/login`.
4. JWT Token is generated.
5. Token is stored in browser Local Storage.
6. Every secured API sends

```
Authorization: Bearer <JWT_TOKEN>
```

7. JwtFilter validates the token before allowing access.

---

## REST APIs

### Register User

```
POST /auth/register
```

Request

```json
{
  "username": "admin",
  "password": "password123",
  "role": "ADMIN"
}
```

---

### Login

```
POST /auth/login
```

Request

```json
{
  "username": "admin",
  "password": "password123"
}
```

Response

```json
{
  "token": "JWT_TOKEN"
}
```

---

### Create Task

```
POST /Task/create
```

---

### Get All Tasks

```
GET /Task/getall
```

---

### Get Task By ID

```
GET /Task/{id}
```

---

### Update Task

```
PUT /Task/updateTask/{id}
```

---

### Delete Task

```
DELETE /Task/deleteTask/{id}
```

---

## Dashboard

Displays

- Total Tasks
- Pending Tasks
- In Progress Tasks
- Completed Tasks

---

## Database Configuration

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanagement
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## Running the Project

### Clone Repository

```bash
git clone https://github.com/yourusername/task-management-system.git
```

### Navigate

```bash
cd task-management-system
```

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Application runs on

```
http://localhost:8080
```

---

## Future Enhancements

- Admin Dashboard
- Task Search & Filtering
- Task Priority Management
- Due Date Reminder
- Email Notification
- File Upload
- Task Comments
- Team Collaboration
- Role-Based Authorization
- Task Analytics Charts

---

## Author

**Nayana Mali**

Java Full Stack Developer

- Java
- Spring Boot
- Spring Security
- Hibernate
- MySQL
- HTML
- CSS
- JavaScript

---