# Employee Management System

A console-based Employee Management System developed using Java, JDBC, MySQL, and Maven. This project performs complete CRUD (Create, Read, Update, Delete) operations and follows the DAO (Data Access Object) design pattern.

---

## Features

- Add Employee
- View All Employees
- Search Employee by ID
- Update Employee
- Delete Employee
- Menu-Driven Console Application
- MySQL Database Integration
- JDBC Connectivity
- DAO Pattern Implementation
- Maven Project Structure
- Try-with-Resources for Resource Management
- Input Validation

---

## Technologies Used

- Java
- JDBC
- MySQL
- Maven
- Eclipse IDE
- Git
- GitHub

---

## Project Structure

```
EmployeeManagementSystem
│
├── src/main/java
│   ├── com.ems.dao
│   ├── com.ems.model
│   ├── com.ems.util
│   └── com.ems.main
│
├── pom.xml
└── README.md
```

---

## Database Schema

Table Name : employee

| Column | Type |
|---------|------|
| id | INT (Primary Key, Auto Increment) |
| name | VARCHAR(100) |
| department | VARCHAR(100) |
| salary | DOUBLE |

---

## How to Run

1. Clone this repository.
2. Open the project in Eclipse.
3. Create a MySQL database.
4. Create the `employee` table.
5. Update database username and password in `DBConnection.java`.
6. Run `TestConnection.java` or `Main.java`.

---

## Screenshots

### Main Menu

<img width="456" height="367" alt="Main Menu" src="https://github.com/user-attachments/assets/091a7089-f9e0-4c40-b525-80f713547903" />

### Add Employee

<img width="497" height="477" alt="Add Employee" src="https://github.com/user-attachments/assets/b3c02406-9659-420e-b1ea-9dcede221296" />

### View All Employees

<img width="776" height="767" alt="View All Employees" src="https://github.com/user-attachments/assets/28b65f63-0f26-4cf3-871c-39441f79f282" />

### Search Employee

<img width="492" height="443" alt="Search Employee" src="https://github.com/user-attachments/assets/b3a34f23-87fd-40d9-bc19-1c6dddaa5b89" />

---

## Future Improvements

- Spring Boot Version
- REST API
- Login Authentication
- JavaFX / Web UI
- Pagination
- Logging

---

## Author

**Arvind**

GitHub: https://github.com/ArvindArya2002

