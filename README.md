# Student Management System - Hibernate Version

This is a console-based Student Management System implemented using Hibernate ORM (Object-Relational Mapping) for database operations.

## Features

- **Student Management**: Add, view, update, delete, and search students
- **Address Management**: Add addresses to students (OneToOne relationship)
- **Course Management**: Add, view, update, delete, and search courses
- **Enrollment Management**: Enroll students in courses (ManyToMany relationship)
- **Advanced Queries**: Search functionality using HQL (Hibernate Query Language)
- **Statistics**: View system statistics and reports
- **Console Interface**: Enhanced menu-driven interface

## Hibernate Features Demonstrated

- **Entity Mapping**: Using JPA annotations for entity mapping
- **Relationships**: OneToOne (Student-Address) and ManyToMany (Student-Course)
- **HQL Queries**: Hibernate Query Language for database operations
- **Session Management**: Proper session handling and transaction management
- **Cascade Operations**: Automatic handling of related entity operations
- **Lazy Loading**: Efficient loading of related entities

## Database Schema

The application automatically creates the following database tables using Hibernate's `hbm2ddl.auto=update`:

### Students Table
```sql
CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);
```

### Addresses Table
```sql
CREATE TABLE addresses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    street VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    zip_code VARCHAR(255) NOT NULL,
    student_id BIGINT,
    FOREIGN KEY (student_id) REFERENCES students(id)
);
```

### Courses Table
```sql
CREATE TABLE courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    code VARCHAR(255) NOT NULL UNIQUE
);
```

### Student_Courses Junction Table
```sql
CREATE TABLE student_courses (
    student_id BIGINT,
    course_id BIGINT,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);
```

## Prerequisites

1. **Java 8 or higher**
2. **MySQL Server** (version 5.7 or higher)
3. **Maven** (for dependency management)

## Setup Instructions

### 1. Database Setup

1. Install and start MySQL server
2. Create a database named `student_management_hibernate_db`:
   ```sql
   CREATE DATABASE student_management_hibernate_db;
   ```
3. Create a MySQL user (optional, or use root):
   ```sql
   CREATE USER 'hibernate_user'@'localhost' IDENTIFIED BY 'password';
   GRANT ALL PRIVILEGES ON student_management_hibernate_db.* TO 'hibernate_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

### 2. Application Configuration

1. Open `src/main/resources/hibernate.cfg.xml`
2. Update the database connection parameters:
   ```xml
   <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/student_management_hibernate_db?useSSL=false&amp;serverTimezone=UTC</property>
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">your_password</property>
   ```

### 3. Build and Run

1. Navigate to the project directory:
   ```bash
   cd student-management-hibernate
   ```

2. Compile the project using Maven:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.hibernate.StudentManagementApp"
   ```

## Usage

When you run the application, you'll see an enhanced menu-driven interface:

```
=== Student Management System (Hibernate Version) ===
Welcome to the Student Management System!

=== MAIN MENU ===
1. Student Management
2. Course Management
3. Enrollment Management
4. Display All Data
5. Display Statistics
0. Exit
==================
```

### Student Management
- Add new students with name and email
- View all students with their addresses and course counts
- Search students by name (partial matching)
- Update student information
- Delete students (with automatic cleanup of relationships)
- Add addresses to students

### Course Management
- Add new courses with title and code
- View all courses with student counts
- Search courses by title (partial matching)
- Update course information
- Delete courses (with automatic cleanup of relationships)

### Enrollment Management
- Enroll students in courses
- Remove students from courses
- View courses for a specific student
- View students enrolled in a specific course

### Statistics
- View total counts of students, courses, and addresses
- View courses with no enrolled students

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── example/
│   │           └── hibernate/
│   │               ├── dao/
│   │               │   ├── StudentDAO.java
│   │               │   ├── AddressDAO.java
│   │               │   └── CourseDAO.java
│   │               ├── model/
│   │               │   ├── Student.java
│   │               │   ├── Address.java
│   │               │   └── Course.java
│   │               ├── util/
│   │               │   └── HibernateUtil.java
│   │               └── StudentManagementApp.java
│   └── resources/
│       └── hibernate.cfg.xml
└── pom.xml
```

## Key Hibernate Concepts Demonstrated

1. **Entity Mapping**: Using JPA annotations (@Entity, @Table, @Id, @Column)
2. **Relationship Mapping**: @OneToOne, @ManyToMany, @JoinColumn, @JoinTable
3. **Session Management**: SessionFactory and Session lifecycle
4. **Transaction Management**: Explicit transaction handling with commit/rollback
5. **HQL (Hibernate Query Language)**: Object-oriented query language
6. **Cascade Types**: Automatic propagation of operations to related entities
7. **Fetch Types**: Lazy and eager loading strategies
8. **Bidirectional Relationships**: Proper management of both sides of relationships

## Dependencies

- Hibernate Core 5.6.15.Final
- MySQL Connector/J 8.0.28
- JPA API 2.2

## Configuration Options

### hibernate.cfg.xml Key Properties

- `hibernate.hbm2ddl.auto=update`: Automatically update database schema
- `hibernate.show_sql=true`: Display generated SQL queries
- `hibernate.format_sql=true`: Format SQL queries for readability
- `hibernate.dialect=MySQL8Dialect`: MySQL-specific SQL dialect

## Troubleshooting

### Common Issues

1. **Hibernate Configuration Error**: 
   - Check if `hibernate.cfg.xml` is in the classpath
   - Verify database connection parameters
   - Ensure all entity classes are listed in the configuration

2. **LazyInitializationException**: 
   - This occurs when accessing lazy-loaded properties outside of a session
   - The application handles this by loading related data within active sessions

3. **ConstraintViolationException**: 
   - Check for duplicate email addresses or course codes
   - Verify foreign key constraints

### Database Connection Test

The application includes a Hibernate configuration test that runs on startup. If the test fails, check your database configuration and ensure the database server is running.

## Advantages of Hibernate over JDBC

1. **Reduced Boilerplate Code**: No manual ResultSet processing or SQL writing for basic operations
2. **Object-Relational Mapping**: Automatic conversion between Java objects and database tables
3. **HQL**: Object-oriented query language instead of SQL
4. **Automatic Relationship Management**: Hibernate handles foreign keys and joins automatically
5. **Caching**: Built-in first-level and optional second-level caching
6. **Database Independence**: Same code works with different databases
7. **Transaction Management**: Simplified transaction handling

## Learning Objectives

This Hibernate version demonstrates:
- How ORM simplifies database operations
- Entity relationship mapping using annotations
- HQL for object-oriented querying
- Session and transaction management
- The benefits of using an ORM framework over raw JDBC

## Next Steps

After understanding this Hibernate implementation, you can:
1. Compare it with the JDBC version to see the reduction in boilerplate code
2. Examine the JPA version to understand how JPA standardizes ORM operations
3. Notice how Spring Data JPA further simplifies data access in the Spring Boot version

