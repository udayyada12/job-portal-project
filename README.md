# Job Portal Management System

A complete full-stack web application built with Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf, and MySQL.

## Features
- **Role-based Access:** Student, Employer, and Admin roles.
- **Student Dashboard:** Register, maintain profile, upload resume, search/filter jobs, apply for jobs, and track applications.
- **Employer Dashboard:** Register, post jobs, manage jobs, view applicants, update applicant status.
- **Admin Dashboard:** View overall statistics, manage users, and manage jobs.
- **Security:** Spring Security with BCrypt password hashing.

## Tech Stack
- Java 17
- Spring Boot 3.2.x
- Spring MVC, Spring Security, Spring Data JPA
- Thymeleaf, HTML5, CSS3, Bootstrap 5
- MySQL

## Setup Instructions for Eclipse

1. **Database Setup**
   - Install MySQL Server if you don't have it.
   - Create a new database named `jobportal`:
     ```sql
     CREATE DATABASE jobportal;
     ```
   - *Note:* The application uses `root` as both username and password by default. If your MySQL credentials are different, update them in `src/main/resources/application.properties`.

2. **Importing into Eclipse**
   - Open Eclipse IDE.
   - Go to `File` -> `Import...`
   - Expand the `Maven` folder and select `Existing Maven Projects`, then click `Next`.
   - Click `Browse` and select the `JobPortal` root folder (where the `pom.xml` is located).
   - Ensure the `pom.xml` is checked in the Projects list, and click `Finish`.
   - Wait for Eclipse to download all dependencies and build the project.

3. **Running the Application**
   - Once the project is built, locate `JobPortalApplication.java` in `src/main/java/com/jobportal`.
   - Right-click on `JobPortalApplication.java` -> `Run As` -> `Java Application` (or `Spring Boot App` if you have STS installed).
   - The server will start on `http://localhost:8080`.

## Default Credentials (Seed Data)
On the first run, sample data is automatically generated.

- **Admin Account**
  - Email: `admin@jobportal.com`
  - Password: `admin123`

- **Employer Account**
  - Email: `employer@jobportal.com`
  - Password: `employer123`

- **Student Account**
  - Email: `student@jobportal.com`
  - Password: `student123`

## Notes
- Resumes uploaded by students will be saved locally in a folder named `uploads` in the project root directory.
