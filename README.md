# Employee Details Processing

A Spring Boot REST API application to manage employee details using **H2 Database** and **JSON File** as data sources.

This project is developed as part of a technical assignment and follows **enterprise-level best practices** including layered architecture, validation, and global exception handling.

---

##  Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- H2 In-Memory Database
- Jackson (JSON Processing)
- Maven
- Lombok
- Jakarta Validation

---

##  Project Architecture
controller → service → repository → database / json
↓
exception handling


### Layers
- **Controller** – Handles HTTP requests and responses
- **Service** – Contains business logic
- **Repository** – Data access layer (JPA)
- **Exception** – Global exception handling
- **Model** – Entity and validation rules

---

##  Data Sources

This application supports **two data sources**:
- **DB** → H2 In-Memory Database
- **JSON** → Local JSON file (`emp.json`)

The data source is selected using a request parameter:



source=DB
source=JSON


---

##  How to Run the Application

### Using Maven Wrapper (Recommended)

```bash
.\mvnw clean install
java -jar target/employee-0.0.1-SNAPSHOT.jar


The application runs on:

http://localhost:8080

   API Endpoints
Create Employee
POST /employees?source=DB
POST /employees?source=JSON

Get All Employees
GET /employees?source=DB
GET /employees?source=JSON

Get Employee by ID
GET /employees/{id}?source=DB
GET /employees/{id}?source=JSON

Search Employees
GET /employees/search/name?source=DB&name=John
GET /employees/search/department?source=JSON&department=IT
GET /employees/search?source=DB&name=John&department=IT

Update Employee
PUT /employees/{id}?source=DB
PUT /employees/{id}?source=JSON

Delete Employee
DELETE /employees/{id}?source=DB
DELETE /employees/{id}?source=JSON

 Validation Rules

Name, Department, Address → Cannot be empty

Phone Number → Must be unique and in international format

Salary → Minimum 1000

Join Date → Auto-generated, immutable

❗ Exception Handling

Handled globally using @RestControllerAdvice:

Resource Not Found → 404 NOT FOUND

Validation Errors → 400 BAD REQUEST

Duplicate Phone → 409 CONFLICT

General Errors → 400 BAD REQUEST

🧪 Database Console (H2)
http://localhost:8080/h2-console


JDBC URL:

jdbc:h2:mem:employeedb

