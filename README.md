# Placement Cell - Candidate Portal

A Java web application for a college placement cell. Candidates can sign up, log in, and see the list of registered candidates. It was built as a Web Application Development lab project (Unit I: Servlet API).

## Features

- Candidate sign-up with HTML5 validation and a duplicate-username check
- Login with session management and an account lock after 3 failed attempts
- Welcome page listing all candidates, with the logged-in user's email
- Delete candidate records
- Servlet form processing, session tracking, and cookie demos (Exercises 1 to 3)

## Tech Stack

| Area | Technology |
|------|-----------|
| Language | Java 17+ |
| Web | Servlets (Apache Tomcat 9) |
| Database | MySQL 8 with JDBC (MySQL Connector/J 8.x) |
| Frontend | HTML5, CSS3 |
| IDE | Eclipse IDE for Enterprise Java |

Tomcat 9 uses `javax.servlet` imports. Tomcat 10 and later use `jakarta.servlet`.

## Project Structure

```
e1/
├── database/
│   └── schema.sql                 Creates the database and table
├── src/
│   ├── db.properties.example      Template for database settings
│   └── in/kce/wad/
│       ├── model/User.java        Holds one user's data
│       ├── dao/UserDAO.java       All SQL queries (the only class that touches the database)
│       ├── servlet/               Signup, Login, Welcome, Delete, and exercise servlets
│       └── util/DBUtil.java       Opens the database connection
└── WebContent/
    ├── css/style.css              Styling
    ├── signup.html
    ├── login.html
    └── WEB-INF/lib/               Put the MySQL driver JAR here
```

## Setup

1. **Create the database.** Run `database/schema.sql` in MySQL Workbench.
2. **Add your database settings.** Copy `src/db.properties.example` to `src/db.properties`, then set your MySQL password. This file is not stored in GitHub.
3. **Add the MySQL driver.** Download MySQL Connector/J 8.x from the MySQL website and copy the `.jar` file into `WebContent/WEB-INF/lib/`.
4. **Run the project.** In Eclipse, right-click the project → **Run As → Run on Server** → choose Tomcat 9.
5. **Open the app** at `http://localhost:8080/<project-name>/signup.html`.

## Security Notes

- Database credentials are kept outside the Java source code.
- Passwords are stored as plain text, which is acceptable for a lab exercise. A production system should hash passwords with a library such as BCrypt.

## Author

Sakthi, B.Tech Information Technology, Karpagam Institute of Technology, Coimbatore