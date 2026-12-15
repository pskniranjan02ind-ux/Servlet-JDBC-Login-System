# Servlet-JDBC-Login-System

## About the Project
The Servlet-JDBC-Login-System is a Java web application developed using Java Servlets, JDBC, and MySQL.

It provides user registration and login functionality with database connectivity.

## Technologies Used
- Java
- Java Servlets
- JDBC
- MySQL
- HTML
- Apache Tomcat 9.0
- Eclipse IDE

## Project Structure

```text
main/
├── java/
│   └── in/kce/wad/
│       ├── dao/
│       │   └── UserDAO.java
│       ├── model/
│       │   └── User.java
│       ├── servlet/
│       │   ├── LoginServlet.java
│       │   ├── SignupServlet.java
│       │   └── WelcomeServlet.java
│       └── util/
│           └── DBUtil.java
└── webapp/
    ├── META-INF/
    ├── WEB-INF/
    │   └── lib/
    ├── index.html
    └── login.html
```

## Database Setup

Create the database:

```sql
CREATE DATABASE blood_bank;

USE blood_bank;
```

Create the user table:

```sql
CREATE TABLE blood_bank_users (
    id INT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(100),
    email VARCHAR(100),
     PRIMARY KEY (id),
    UNIQUE KEY username (username)
);
```

## How to Run
1. Install Java JDK.
2. Install Eclipse IDE.
3. Install Apache Tomcat 9.
4. Install MySQL Server.
5. Import the project into Eclipse.
6. Configure MySQL database connection.
7. Run the project on Apache Tomcat.
8. Open the application in your browser.

## Developer
Developed as a self learning project.

