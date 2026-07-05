# Student Management System

A console-based full-stack Java application for managing students, courses,
and grades, backed by a MySQL database.

## Features

- Full CRUD (Create, Read, Update, Delete) for **Students**, **Courses**, and **Enrollments**
- Enroll students in courses and assign letter grades
- Automatic transcript generation (JOIN query across enrollments/students/courses)
- Credit-weighted GPA calculation
- Clean OOP design:
  - **Inheritance** — `Student` and `Instructor` extend an abstract `Person` class
  - **Encapsulation** — all model fields are private with validated getters/setters
  - **Polymorphism** — `getDetails()` is overridden per subclass and invoked through a `Person` reference
  - **Abstraction** — `CrudOperations<T>` generic interface standardizes every DAO

## Project Structure

```
StudentManagementSystem/
├── schema.sql                     # MySQL schema + sample seed data
├── README.md
└── src/com/sms/
    ├── Main.java                  # Console menu / entry point
    ├── model/
    │   ├── Person.java            # abstract base class
    │   ├── Student.java           # extends Person
    │   ├── Instructor.java        # extends Person
    │   ├── Course.java
    │   └── Enrollment.java        # links a Student to a Course + grade
    ├── dao/
    │   ├── CrudOperations.java    # generic CRUD interface
    │   ├── DBConnection.java      # JDBC connection manager
    │   ├── StudentDAO.java
    │   ├── CourseDAO.java
    │   └── EnrollmentDAO.java
    └── util/
        └── GpaCalculator.java     # credit-weighted GPA math
```

## Prerequisites

- JDK 11 or later
- MySQL Server 8.x (or compatible)
- MySQL Connector/J (JDBC driver) — download the jar from
  https://dev.mysql.com/downloads/connector/j/ (or via Maven, see below)

## Setup

1. **Create the database.**

   ```bash
   mysql -u root -p < schema.sql
   ```

   This creates the `sms_db` database with `students`, `courses`, and
   `enrollments` tables, plus a few sample rows so you can try the app
   immediately.

2. **Point the app at your database.**

   Edit `src/com/sms/dao/DBConnection.java` and set your MySQL username/password:

   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/sms_db?useSSL=false&serverTimezone=UTC";
   private static final String USER = "root";
   private static final String PASSWORD = "your_password";
   ```

3. **Compile and run** (with the MySQL connector jar on the classpath):

   ```bash
   javac -cp ".:mysql-connector-j-8.x.x.jar" -d bin $(find src -name "*.java")
   java  -cp "bin:mysql-connector-j-8.x.x.jar" com.sms.Main
   ```

   On Windows, replace `:` with `;` in the classpath.

   ### Using Maven instead
   If you prefer Maven, add this dependency to a `pom.xml`:
   ```xml
   <dependency>
       <groupId>com.mysql</groupId>
       <artifactId>mysql-connector-j</artifactId>
       <version>8.4.0</version>
   </dependency>
   ```

## Using the App

Once running, you'll see a text menu:

```
===== STUDENT MANAGEMENT SYSTEM =====
1. Manage Students
2. Manage Courses
3. Manage Enrollments & Grades
0. Exit
```

Typical workflow:
1. Add a few students (option 1 → 1) and courses (option 2 → 1).
2. Enroll a student in a course (option 3 → 1).
3. Assign a grade to that enrollment (option 3 → 2).
4. Recalculate the student's GPA (option 3 → 4).
5. View the student's full transcript (option 1 → 3).

## Notes / Possible Extensions

- Swap the console UI for a JavaFX or Spring Boot + REST front end without
  touching the DAO layer — that's the point of the `CrudOperations<T>` abstraction.
- Add authentication/roles by extending `Person` further (e.g. an `Admin` subclass).
- Add input validation exceptions and a custom `SmsException` hierarchy.
