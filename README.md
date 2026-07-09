# WorkSync Portal

A web-based Employee Management System built using Java, Spring Boot, Spring Security, Thymeleaf, and MySQL. The application provides secure employee management with authentication, CRUD operations, and a responsive user interface.

---

## Features

- User Registration and Login
- Spring Security Authentication
- Employee Management (Create, Read, Update, Delete)
- Search Employees
- Responsive Bootstrap UI
- Form Validation
- MySQL Database Integration
- Spring Data JPA
- MVC Architecture

---

## Tech Stack

- Java 17+
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL
- Maven
- Bootstrap 5
- HTML5
- CSS3

---

## Project Structure

```
src
├── main
│   ├── java
│   ├── resources
│   │   ├── static
│   │   ├── templates
│   │   └── application.properties
└── test
```

---

## Prerequisites

- Java JDK 17 or above
- Maven
- MySQL
- IDE (IntelliJ IDEA / VS Code / Eclipse)

---

## Installation

1. Clone the repository

```bash
git clone https://github.com/pragna-v/WorkSyncPortal.git
```

2. Navigate to the project

```bash
cd WorkSyncPortal
```

3. Configure MySQL in

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/worksync_db
spring.datasource.username=root
spring.datasource.password=your_password
```

4. Build the project

```bash
mvn clean install
```

5. Run the application

```bash
mvn spring-boot:run
```

6. Open

```
http://localhost:8080
```

---

## Screenshots

Add screenshots here after running the project.

- Login Page
- Registration Page
- Dashboard
- Employee List
- Add Employee

---

## Future Enhancements

- Dashboard Analytics
- Employee Search Filters
- Pagination
- REST APIs
- Email Notifications
- Role-Based Access Control
- Docker Deployment
- CI/CD Integration using GitHub Actions

---

## Author

**Vulli Pragna**

GitHub:
https://github.com/pragna-v

Email:
vullipragna19@gmail.com

---

## License

This project is developed for learning and portfolio purposes.