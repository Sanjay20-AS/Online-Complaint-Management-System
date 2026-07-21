# Online Complaint Management System

Production-ready Spring Boot complaint tracking platform for users and administrators. The application supports JWT authentication, role-based access control, complaint submission, complaint lifecycle management, comments, feedback, filtering, pagination, and Swagger/OpenAPI documentation.

## Overview

This project models a typical campus or enterprise complaint workflow:

- Users register and log in.
- Users submit complaints and track their status.
- Users add follow-up comments and post feedback after resolution.
- Administrators review complaints, assign ownership, update priorities, change statuses, and close issues.

The default local runtime uses an embedded H2 database so the application can start without external setup. MySQL is still supported through environment variables for production usage.

## Features

- JWT-based authentication
- Role-based authorization for `USER` and `ADMIN`
- Complaint creation, editing before assignment, and tracking
- Commenting and feedback after resolution
- Admin complaint search, filtering, assignment, and status updates
- Global exception handling
- Bean Validation on request DTOs
- Pagination and sorting
- Swagger/OpenAPI UI
- UUID-based complaint identifiers

## Tech Stack

- Java 21
- Spring Boot 3.4.x
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT (`jjwt`)
- Hibernate
- H2 for local runtime
- MySQL for production
- Maven
- Lombok-free entities with explicit getters/setters
- Bean Validation
- Springdoc OpenAPI
- JUnit 5
- Mockito

## Project Structure

```text
src/main/java/com/onlinecomplaint/
	config/
	controller/
	dto/
	entity/
	exception/
	repository/
	security/
	service/
	util/
	OnlineComplaintApplication.java

src/main/resources/
	application.properties
	data.sql
```

## Prerequisites

- Java 21 or later
- Maven 3.9+ or the bundled Maven zip used during setup
- Optional: MySQL 8 if you want to run against MySQL instead of H2

## Run Locally

### Option 1: Default H2 runtime

This is the easiest way to run the app locally.

```powershell
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

### Option 2: Use your own MySQL database

Set environment variables before starting the app:

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:mysql://localhost:3306/online_complaint_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:SPRING_DATASOURCE_USERNAME = "root"
$env:SPRING_DATASOURCE_PASSWORD = "your-password"
$env:SPRING_DATASOURCE_DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver"
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

## Application URLs

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console

## Default Configuration

The application defaults to:

- H2 in-memory database
- port `8080`
- schema auto-update via Hibernate

Relevant settings are in [application.properties](src/main/resources/application.properties).

## Core API Endpoints

### Auth

- `POST /api/auth/register`
- `POST /api/auth/login`

### User complaints

- `POST /api/complaints`
- `PUT /api/complaints/{complaintId}`
- `POST /api/complaints/{complaintId}/comments`
- `POST /api/complaints/{complaintId}/feedback`
- `GET /api/complaints/me`
- `GET /api/complaints/recent`

### Admin

- `GET /api/admin/complaints`
- `PUT /api/admin/complaints/{complaintId}/status`
- `POST /api/admin/complaints/{complaintId}/assign`
- `POST /api/admin/complaints/{complaintId}/close`

## Sample Requests

### Register

```json
{
	"fullName": "Asha Patel",
	"email": "asha@example.com",
	"password": "Password@123",
	"roles": ["USER"]
}
```

### Login

```json
{
	"email": "asha@example.com",
	"password": "Password@123"
}
```

### Create complaint

```json
{
	"title": "Library Wi-Fi not working",
	"description": "Wi-Fi keeps disconnecting on the second floor of the library.",
	"category": "LIBRARY",
	"priority": "HIGH"
}
```

## Example Response

```json
{
	"complaintId": "d2d8b1c0-5c8b-4f80-9d8d-1ed6f0f2a3a4",
	"title": "Library Wi-Fi not working",
	"description": "Wi-Fi keeps disconnecting on the second floor of the library.",
	"category": "LIBRARY",
	"priority": "HIGH",
	"status": "OPEN",
	"createdAt": "2026-07-22T00:00:00",
	"updatedAt": "2026-07-22T00:00:00",
	"assignedAdmin": null,
	"resolutionNotes": null,
	"comments": [],
	"feedback": null
}
```

## Security Notes

- Passwords are hashed with BCrypt.
- JWT is used for stateless authentication.
- Admin endpoints are protected with role-based authorization.
- For production, replace the default JWT secret in environment variables.

## Testing

The project includes the testing stack in the build, and the application has already been validated with Maven compile and startup checks. Add unit tests under `src/test/java` for services and controllers as the next step.

## Deployment Guide

1. Set a production-grade `APP_JWT_SECRET`.
2. Point `SPRING_DATASOURCE_URL` to your MySQL database.
3. Set database username and password through environment variables or a secrets store.
4. Build the artifact:

```bash
mvn clean package
```

5. Run the jar:

```bash
java -jar target/online-complaint-management-system-1.0.0-SNAPSHOT.jar
```

## Troubleshooting

- If Maven is not on PATH, use the bundled Maven command shown above.
- If the app fails on MySQL connection, verify your database is running and the datasource variables are correct.
- If Swagger UI shows a 500, make sure you are using the current springdoc dependency version from `pom.xml`.

## Screenshots

Use the `screenshots/` folder to store UI captures or Swagger captures for documentation and demos.

## Roadmap

- Add unit tests for service and controller layers
- Add reporting/dashboard endpoints
- Add production database migration scripts
- Add Postman collection
- Add CI/CD pipeline instructions
- Add interview questions and answers

## License

No license has been specified for this repository yet.
<<<<<<< HEAD
# Online Complaint Management System

Production-ready Spring Boot complaint tracking platform for users and administrators. The application supports JWT authentication, role-based access control, complaint submission, complaint lifecycle management, comments, feedback, filtering, pagination, and Swagger/OpenAPI documentation.

## Overview

This project models a typical campus or enterprise complaint workflow:

- Users register and log in.
- Users submit complaints and track their status.
- Users add follow-up comments and post feedback after resolution.
- Administrators review complaints, assign ownership, update priorities, change statuses, and close issues.

The default local runtime uses an embedded H2 database so the application can start without external setup. MySQL is still supported through environment variables for production usage.

## Features

- JWT-based authentication
- Role-based authorization for `USER` and `ADMIN`
- Complaint creation, editing before assignment, and tracking
- Commenting and feedback after resolution
- Admin complaint search, filtering, assignment, and status updates
- Global exception handling
- Bean Validation on request DTOs
- Pagination and sorting
- Swagger/OpenAPI UI
- UUID-based complaint identifiers

## Tech Stack

- Java 21
- Spring Boot 3.4.x
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT (`jjwt`)
- Hibernate
- H2 for local runtime
- MySQL for production
- Maven
- Lombok-free entities with explicit getters/setters
- Bean Validation
- Springdoc OpenAPI
- JUnit 5
- Mockito

## Project Structure

```text
src/main/java/com/onlinecomplaint/
	config/
	controller/
	dto/
	entity/
	exception/
	repository/
	security/
	service/
	util/
	OnlineComplaintApplication.java

src/main/resources/
	application.properties
	data.sql
```

## Prerequisites

- Java 21 or later
- Maven 3.9+ or the bundled Maven zip used during setup
- Optional: MySQL 8 if you want to run against MySQL instead of H2

## Run Locally

### Option 1: Default H2 runtime

This is the easiest way to run the app locally.

```powershell
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

### Option 2: Use your own MySQL database

Set environment variables before starting the app:

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:mysql://localhost:3306/online_complaint_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:SPRING_DATASOURCE_USERNAME = "root"
$env:SPRING_DATASOURCE_PASSWORD = "your-password"
$env:SPRING_DATASOURCE_DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver"
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

## Application URLs

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console

## Default Configuration

The application defaults to:

- H2 in-memory database
- port `8080`
- schema auto-update via Hibernate

Relevant settings are in [application.properties](src/main/resources/application.properties).

## Core API Endpoints

### Auth

- `POST /api/auth/register`
- `POST /api/auth/login`

### User complaints

- `POST /api/complaints`
- `PUT /api/complaints/{complaintId}`
- `POST /api/complaints/{complaintId}/comments`
- `POST /api/complaints/{complaintId}/feedback`
- `GET /api/complaints/me`
- `GET /api/complaints/recent`

### Admin

- `GET /api/admin/complaints`
- `PUT /api/admin/complaints/{complaintId}/status`
- `POST /api/admin/complaints/{complaintId}/assign`
- `POST /api/admin/complaints/{complaintId}/close`

## Sample Requests

### Register

```json
{
	"fullName": "Asha Patel",
	"email": "asha@example.com",
	"password": "Password@123",
	"roles": ["USER"]
}
```

### Login

```json
{
	"email": "asha@example.com",
	"password": "Password@123"
}
```

### Create complaint

```json
{
	"title": "Library Wi-Fi not working",
	"description": "Wi-Fi keeps disconnecting on the second floor of the library.",
	"category": "LIBRARY",
	"priority": "HIGH"
}
```

## Example Response

```json
{
	"complaintId": "d2d8b1c0-5c8b-4f80-9d8d-1ed6f0f2a3a4",
	"title": "Library Wi-Fi not working",
	"description": "Wi-Fi keeps disconnecting on the second floor of the library.",
	"category": "LIBRARY",
	"priority": "HIGH",
	"status": "OPEN",
	"createdAt": "2026-07-22T00:00:00",
	"updatedAt": "2026-07-22T00:00:00",
	"assignedAdmin": null,
	"resolutionNotes": null,
	"comments": [],
	"feedback": null
}
```

## Security Notes

- Passwords are hashed with BCrypt.
- JWT is used for stateless authentication.
- Admin endpoints are protected with role-based authorization.
- For production, replace the default JWT secret in environment variables.

## Testing

The project includes the testing stack in the build, and the application has already been validated with Maven compile and startup checks. Add unit tests under `src/test/java` for services and controllers as the next step.

## Deployment Guide

1. Set a production-grade `APP_JWT_SECRET`.
2. Point `SPRING_DATASOURCE_URL` to your MySQL database.
3. Set database username and password through environment variables or a secrets store.
4. Build the artifact:

```bash
mvn clean package
```

5. Run the jar:

```bash
java -jar target/online-complaint-management-system-1.0.0-SNAPSHOT.jar
```

## Troubleshooting

- If Maven is not on PATH, use the bundled Maven command shown above.
- If the app fails on MySQL connection, verify your database is running and the datasource variables are correct.
- If Swagger UI shows a 500, make sure you are using the current springdoc dependency version from `pom.xml`.

## Screenshots

Use the `screenshots/` folder to store UI captures or Swagger captures for documentation and demos.

## Roadmap

- Add unit tests for service and controller layers
- Add reporting/dashboard endpoints
- Add production database migration scripts
- Add Postman collection
- Add CI/CD pipeline instructions
- Add interview questions and answers

## License

No license has been specified for this repository yet.
# Online Complaint Management System

Production-ready Spring Boot complaint tracking platform for users and administrators. The application supports JWT authentication, role-based access control, complaint submission, complaint lifecycle management, comments, feedback, filtering, pagination, and Swagger/OpenAPI documentation.

## Overview

This project models a typical campus or enterprise complaint workflow:

- Users register and log in.
- Users submit complaints and track their status.
- Users add follow-up comments and post feedback after resolution.
- Administrators review complaints, assign ownership, update priorities, change statuses, and close issues.

The default local runtime uses an embedded H2 database so the application can start without external setup. MySQL is still supported through environment variables for production usage.

## Features

- JWT-based authentication
- Role-based authorization for `USER` and `ADMIN`
- Complaint creation, editing before assignment, and tracking
- Commenting and feedback after resolution
- Admin complaint search, filtering, assignment, and status updates
- Global exception handling
- Bean Validation on request DTOs
- Pagination and sorting
- Swagger/OpenAPI UI
- UUID-based complaint identifiers

## Tech Stack

- Java 21
- Spring Boot 3.4.x
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT (jjwt)
- Hibernate
- H2 for local runtime
- MySQL for production
- Maven
- Lombok-free entities with explicit getters/setters
- Bean Validation
- Springdoc OpenAPI
- JUnit 5
- Mockito

## Project Structure

```text
src/main/java/com/onlinecomplaint/
	config/
	controller/
	dto/
	entity/
	exception/
	repository/
	security/
	service/
	util/
	OnlineComplaintApplication.java

src/main/resources/
	application.properties
	data.sql
```

## Prerequisites

- Java 21 or later
- Maven 3.9+ or the bundled Maven zip used during setup
- Optional: MySQL 8 if you want to run against MySQL instead of H2

## Run Locally

### Option 1: Default H2 runtime

This is the easiest way to run the app locally.

```powershell
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

### Option 2: Use your own MySQL database

Set environment variables before starting the app:

```powershell
$env:SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/online_complaint_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:SPRING_DATASOURCE_USERNAME="root"
$env:SPRING_DATASOURCE_PASSWORD="your-password"
$env:SPRING_DATASOURCE_DRIVER_CLASS_NAME="com.mysql.cj.jdbc.Driver"
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

## Application URLs

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console

## Default Configuration

The application defaults to:

- H2 in-memory database
- port `8080`
- schema auto-update via Hibernate

Relevant settings are in [application.properties](src/main/resources/application.properties).

## Core API Endpoints

### Auth

- `POST /api/auth/register`
- `POST /api/auth/login`

### User complaints

- `POST /api/complaints`
- `PUT /api/complaints/{complaintId}`
- `POST /api/complaints/{complaintId}/comments`
- `POST /api/complaints/{complaintId}/feedback`
- `GET /api/complaints/me`
- `GET /api/complaints/recent`

### Admin

- `GET /api/admin/complaints`
- `PUT /api/admin/complaints/{complaintId}/status`
- `POST /api/admin/complaints/{complaintId}/assign`
- `POST /api/admin/complaints/{complaintId}/close`

## Sample Requests

### Register

```json
{
	"fullName": "Asha Patel",
	"email": "asha@example.com",
	"password": "Password@123",
	"roles": ["USER"]
}
```

### Login

```json
{
	"email": "asha@example.com",
	"password": "Password@123"
}
```

### Create complaint

```json
{
	"title": "Library Wi-Fi not working",
	"description": "Wi-Fi keeps disconnecting on the second floor of the library.",
	"category": "LIBRARY",
	"priority": "HIGH"
}
```

## Example Response

```json
{
	"complaintId": "d2d8b1c0-5c8b-4f80-9d8d-1ed6f0f2a3a4",
	"title": "Library Wi-Fi not working",
	"description": "Wi-Fi keeps disconnecting on the second floor of the library.",
	"category": "LIBRARY",
	"priority": "HIGH",
	"status": "OPEN",
	"createdAt": "2026-07-22T00:00:00",
	"updatedAt": "2026-07-22T00:00:00",
	"assignedAdmin": null,
	"resolutionNotes": null,
	"comments": [],
	"feedback": null
}
```

## Security Notes

- Passwords are hashed with BCrypt.
- JWT is used for stateless authentication.
- Admin endpoints are protected with role-based authorization.
- For production, replace the default JWT secret in environment variables.

## Testing

The project includes the testing stack in the build, and the application has already been validated with Maven compile and startup checks. Add unit tests under `src/test/java` for services and controllers as the next step.

## Deployment Guide

1. Set a production-grade `APP_JWT_SECRET`.
2. Point `SPRING_DATASOURCE_URL` to your MySQL database.
3. Set database username and password through environment variables or a secrets store.
4. Build the artifact:

```bash
mvn clean package
```

5. Run the jar:

```bash
java -jar target/online-complaint-management-system-1.0.0-SNAPSHOT.jar
```

## Troubleshooting

- If Maven is not on PATH, use the bundled Maven command shown above.
- If the app fails on MySQL connection, verify your database is running and the datasource variables are correct.
- If Swagger UI shows a 500, make sure you are using the current springdoc dependency version from `pom.xml`.

## Screenshots

Use the `screenshots/` folder to store UI captures or Swagger captures for documentation and demos.

## Roadmap

- Add unit tests for service and controller layers
- Add reporting/dashboard endpoints
- Add production database migration scripts
- Add Postman collection
- Add CI/CD pipeline instructions
- Add interview questions and answers

## License

No license has been specified for this repository yet.
#
 
 
=======
# Online Complaint Management System

Production-ready Spring Boot complaint tracking platform for users and administrators. The application supports JWT authentication, role-based access control, complaint submission, complaint lifecycle management, comments, feedback, filtering, pagination, and Swagger/OpenAPI documentation.

## Overview

This project models a typical campus or enterprise complaint workflow:

- Users register and log in.
- Users submit complaints and track their status.
- Users add follow-up comments and post feedback after resolution.
- Administrators review complaints, assign ownership, update priorities, change statuses, and close issues.

The default local runtime uses an embedded H2 database so the application can start without external setup. MySQL is still supported through environment variables for production usage.

## Features

- JWT-based authentication
- Role-based authorization for `USER` and `ADMIN`
- Complaint creation, editing before assignment, and tracking
- Commenting and feedback after resolution
- Admin complaint search, filtering, assignment, and status updates
- Global exception handling
- Bean Validation on request DTOs
- Pagination and sorting
- Swagger/OpenAPI UI
- UUID-based complaint identifiers

## Tech Stack

- Java 21
- Spring Boot 3.4.x
- Spring MVC
- Spring Data JPA
- Spring Security
- JWT (`jjwt`)
- Hibernate
- H2 for local runtime
- MySQL for production
- Maven
- Lombok-free entities with explicit getters/setters
- Bean Validation
- Springdoc OpenAPI
- JUnit 5
- Mockito

## Project Structure

```text
src/main/java/com/onlinecomplaint/
  config/
  controller/
  dto/
  entity/
  exception/
  repository/
  security/
  service/
  util/
  OnlineComplaintApplication.java

src/main/resources/
  application.properties
  data.sql
```

## Prerequisites

- Java 21 or later
- Maven 3.9+ or the bundled Maven zip used during setup
- Optional: MySQL 8 if you want to run against MySQL instead of H2

## Run Locally

### Option 1: Default H2 runtime

This is the easiest way to run the app locally.

```powershell
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

### Option 2: Use your own MySQL database

Set environment variables before starting the app:

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:mysql://localhost:3306/online_complaint_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:SPRING_DATASOURCE_USERNAME = "root"
$env:SPRING_DATASOURCE_PASSWORD = "your-password"
$env:SPRING_DATASOURCE_DRIVER_CLASS_NAME = "com.mysql.cj.jdbc.Driver"
& "$env:TEMP\apache-maven-3.9.11\bin\mvn.cmd" spring-boot:run
```

## Application URLs

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console

## Default Configuration

The application defaults to:

- H2 in-memory database
- port `8080`
- schema auto-update via Hibernate

Relevant settings are in [application.properties](src/main/resources/application.properties).

## Core API Endpoints

### Auth

- `POST /api/auth/register`
- `POST /api/auth/login`

### User complaints

- `POST /api/complaints`
- `PUT /api/complaints/{complaintId}`
- `POST /api/complaints/{complaintId}/comments`
- `POST /api/complaints/{complaintId}/feedback`
- `GET /api/complaints/me`
- `GET /api/complaints/recent`

### Admin

- `GET /api/admin/complaints`
- `PUT /api/admin/complaints/{complaintId}/status`
- `POST /api/admin/complaints/{complaintId}/assign`
- `POST /api/admin/complaints/{complaintId}/close`

## Sample Requests

### Register

```json
{
  "fullName": "Asha Patel",
  "email": "asha@example.com",
  "password": "Password@123",
  "roles": ["USER"]
}
```

### Login

```json
{
  "email": "asha@example.com",
  "password": "Password@123"
}
```

### Create complaint

```json
{
  "title": "Library Wi-Fi not working",
  "description": "Wi-Fi keeps disconnecting on the second floor of the library.",
  "category": "LIBRARY",
  "priority": "HIGH"
}
```

## Example Response

```json
{
  "complaintId": "d2d8b1c0-5c8b-4f80-9d8d-1ed6f0f2a3a4",
  "title": "Library Wi-Fi not working",
  "description": "Wi-Fi keeps disconnecting on the second floor of the library.",
  "category": "LIBRARY",
  "priority": "HIGH",
  "status": "OPEN",
  "createdAt": "2026-07-22T00:00:00",
  "updatedAt": "2026-07-22T00:00:00",
  "assignedAdmin": null,
  "resolutionNotes": null,
  "comments": [],
  "feedback": null
}
```

## Security Notes

- Passwords are hashed with BCrypt.
- JWT is used for stateless authentication.
- Admin endpoints are protected with role-based authorization.
- For production, replace the default JWT secret in environment variables.

## Testing

The project includes the testing stack in the build, and the application has already been validated with Maven compile and startup checks. Add unit tests under `src/test/java` for services and controllers as the next step.

## Deployment Guide

1. Set a production-grade `APP_JWT_SECRET`.
2. Point `SPRING_DATASOURCE_URL` to your MySQL database.
3. Set database username and password through environment variables or a secrets store.
4. Build the artifact:

```bash
mvn clean package
```

5. Run the jar:

```bash
java -jar target/online-complaint-management-system-1.0.0-SNAPSHOT.jar
```

## Troubleshooting

- If Maven is not on PATH, use the bundled Maven command shown above.
- If the app fails on MySQL connection, verify your database is running and the datasource variables are correct.
- If Swagger UI shows a 500, make sure you are using the current springdoc dependency version from `pom.xml`.

## Screenshots

Use the `screenshots/` folder to store UI captures or Swagger captures for documentation and demos.

## Roadmap

- Add unit tests for service and controller layers
- Add reporting/dashboard endpoints
- Add production database migration scripts
- Add Postman collection
- Add CI/CD pipeline instructions
- Add interview questions and answers

## License

No license has been specified for this repository yet.
>>>>>>> 543d64f (first commit)
