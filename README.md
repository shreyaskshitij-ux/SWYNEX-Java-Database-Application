# SWYNEX Java Database Application

## Project Overview
The SWYNEX Java Database Application is a console-based Employee Management System developed using Java and Oracle Database. It performs CRUD (Create, Read, Update, Delete) operations to manage employee records.

## Features
- Add new employee records
- View all employees
- Search employees by Employee ID
- Update employee details
- Delete employee records
- Email validation
- Salary validation
- Duplicate email detection
- Database error handling

## Technologies Used
- Java 21
- Oracle Database 26ai Free
- JDBC
- Maven
- Eclipse IDE
- Oracle JDBC Driver

## Database Details
**Database:** Oracle Database

**Table Name:** SWYNEX_EMPLOYEE

| Column | Description |
|---|---|
| EMP_ID | Employee ID (Primary Key) |
| EMP_NAME | Employee Name |
| EMAIL | Employee Email |
| DEPARTMENT | Department |
| SALARY | Employee Salary |
| JOINING_DATE | Joining Date |

## Project Structure
```text
SWYNEX_Java_Database_Application
│
├── src
│   └── com.swynex.database
│       ├── DBConnection.java
│       ├── model
│       │   └── Employee.java
│       ├── dao
│       │   └── EmployeeDao.java
│       ├── service
│       │   └── EmployeeService.java
│       └── main
│           └── Main.java
│
├── pom.xml
└── README.md
```

## CRUD Operations
1. Create – Add employee records.
2. Read – View and search employee records.
3. Update – Modify employee details.
4. Delete – Remove employee records.

## How to Run
1. Install Java 21 and Oracle Database.
2. Clone or download this repository.
3. Configure Oracle database connection.
4. Update Maven dependencies.
5. Run `Main.java` from Eclipse IDE.

## Testing
The following operations have been tested:
- Employee insertion
- Employee listing
- Employee search
- Employee update
- Employee deletion
- Duplicate email validation
- Invalid email validation
- Invalid salary validation

## Learning Outcomes
- Java Database Connectivity (JDBC)
- SQL queries and PreparedStatement
- CRUD operations
- Exception handling
- Java application development
- Database integration

## Internship
Developed as part of the **SWYNEX Technologies Java Development Internship – Task 3**.

## Author
Shreyas Chudiwala

GitHub: https://github.com/shreyaskshitij-ux
