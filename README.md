# Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL.

## About the Project

This project allows users to manage student records through a Java application connected to a MySQL database using JDBC.

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- Eclipse IDE
- Git and GitHub

## Features

- Add new student records
- View student records
- Search student records
- Update student details
- Delete student records
- Input validation
- Database connectivity using JDBC

## Project Structure

```text
JDBCPractise/
├── src/
│   └── jdbcpractise/
│       ├── DBConnection.java
│       ├── Student.java
│       ├── StudentDAO.java
│       └── Main.java
├── .gitignore
└── README.md
```

## Database Configuration

The application uses MySQL for storing student records.

Database connection details are maintained separately in `db.properties`.

Update the database configuration with your own credentials before running the application.

## How to Run

1. Install Java JDK.
2. Install MySQL.
3. Create the required database and student table.
4. Configure `db.properties`.
5. Add MySQL Connector/J to the project.
6. Run `Main.java`.

## Author

Developed as a Java JDBC project to practice database connectivity and CRUD operations.