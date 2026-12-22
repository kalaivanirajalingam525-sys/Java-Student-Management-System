Java Student Management System

Project Description

A console-based Student Management System developed using Java and MySQL. This application uses JDBC to connect Java with the MySQL database and perform student record management.

Technologies Used

- Java
- MySQL
- JDBC
- PreparedStatement
- VS Code

Features

1. Add Student
2. View All Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit

Database Details

Database Name: student_management

Table Name: students

Table Columns:

- id
- name
- age
- department
- email
- marks

Project Structure

java-student-management-system/
├── src/
│   ├── DBConnection.java
│   ├── StudentManagement.java
│   └── TestConnection.java
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── out/
└── README.md

How to Run

1. Install Java JDK.
2. Install MySQL Server.
3. Create the student_management database and students table.
4. Configure your local MySQL password in DBConnection.java.
5. Add MySQL Connector/J to the project.
6. Compile and run the Java program.

CRUD Operations

- Create: Add new student records.
- Read: View and search student records.
- Update: Modify existing student details.
- Delete: Remove student records.

Author

Kalaivani R