# Friends Directory Application

A web-based Friends Directory application built using **Java, Spring Boot, Maven, Thymeleaf, and PostgreSQL**.

The application allows users to maintain a directory of friends with their contact details. It provides functionality to add, view, edit, delete, search, sort, and paginate friend records.

## 1. Project Information

| Item | Details |
|---|---|
| Project Name | Friends Directory |
| Current Version | 1.0.0 |
| Backend | Java 21 |
| Framework | Spring Boot 3.5.7 |
| Build Tool | Apache Maven |
| Frontend | Thymeleaf, HTML, CSS |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Application Port | 8080 |

## 2. Application Features

- Add new friends.
- View all friends.
- Edit existing friend details.
- Delete friend records.
- Search friends by name or email.
- Display records in alphabetical order.
- Pagination to navigate through records.
- Form validation for user inputs.
- PostgreSQL database integration.
- REST API endpoints for friend management.

## 3. Friend Information

The application maintains the following information:

| Field | Description |
|---|---|
| ID | Unique friend identifier |
| Name | Friend's full name |
| Mobile Number | Contact number |
| Birthdate | Date of birth |
| Email | Email address |

## 4. Technology Architecture

```text
             Web Browser
                  |
                  |
          Spring Boot App
             VM1
          192.168.1.50
             Port 8080
                  |
          -----------------
          |       |       |
       Controller Service Repository
          |               |
          |               |
       Thymeleaf       Spring Data JPA
          |               |
          -----------------
                  |
                  |
           PostgreSQL
              VM2
          192.168.1.30
             Port 5432
                  |
              friendsdb
```

## 5. Project Structure

```text
friends-directory/
│
├── pom.xml
├── README.md
├── .gitignore
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/example/friends/
    │   │       │
    │   │       ├── FriendsApplication.java
    │   │       │
    │   │       ├── controller/
    │   │       │   ├── FriendController.java
    │   │       │   └── FriendPageController.java
    │   │       │
    │   │       ├── model/
    │   │       │   └── Friend.java
    │   │       │
    │   │       ├── repository/
    │   │       │   └── FriendRepository.java
    │   │       │
    │   │       └── service/
    │   │           └── FriendService.java
    │   │
    │   └── resources/
    │       ├── application.properties
    │       ├── templates/
    │       │   └── friends/
    │       │       ├── list.html
    │       │       └── form.html
    │       │
    │       └── static/
    │           └── css/
    │               └── style.css
    │
    └── test/
```

## 6. Prerequisites

Install the following software:

- Ubuntu Linux
- OpenJDK 21
- Apache Maven
- PostgreSQL
- Git

Verify Java and Maven:

```bash
java -version
mvn -version
```

## 7. Database Configuration

Create a PostgreSQL database and application user.

Example database configuration:

```sql
CREATE DATABASE friendsdb;

CREATE USER friendsapp WITH PASSWORD 'YOUR_DATABASE_PASSWORD';

GRANT ALL PRIVILEGES ON DATABASE friendsdb TO friendsapp;
```

For PostgreSQL installations using newer versions, also grant the required schema permissions:

```sql
\c friendsdb

GRANT USAGE, CREATE ON SCHEMA public TO friendsapp;
```

Configure the application using environment variables.

Example `application.properties`:

```properties
spring.application.name=friends-directory

server.port=8080

spring.datasource.url=${DB_URL:jdbc:postgresql://192.168.1.30:5432/friendsdb}
spring.datasource.username=${DB_USERNAME:friendsapp}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

spring.thymeleaf.cache=false
```

Set the database password locally before running the application:

```bash
export DB_PASSWORD='YOUR_DATABASE_PASSWORD'
```

Do not commit database passwords or other secrets to GitHub.

## 8. Clone the Project

Clone the GitHub repository:

```bash
git clone https://github.com/prashanth-vst/friends-directory.git
```

Navigate to the project directory:

```bash
cd friends-directory
```

## 9. Build the Application

Run Maven to download dependencies and compile the project:

```bash
mvn clean install
```

## 10. Run the Application

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The application will start on port 8080.

Open the application in your browser:

```text
http://192.168.1.50:8080/
```

For local access from the development VM:

```text
http://localhost:8080/
```

## 11. REST API Endpoints

The application also provides REST API endpoints.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/friends` | Retrieve all friends |
| GET | `/api/friends/{id}` | Retrieve a friend by ID |
| POST | `/api/friends` | Add a new friend |
| PUT | `/api/friends/{id}` | Update friend details |
| DELETE | `/api/friends/{id}` | Delete a friend |

Example API request:

```bash
curl http://localhost:8080/api/friends
```

## 12. GitHub Repository

**Repository:** https://github.com/prashanth-vst/friends-directory

Current version: `v1.0.0`

### Git Commands

Check project status:

```bash
git status
```

View commit history:

```bash
git log --oneline
```

View available version tags:

```bash
git tag
```

## 13. Version History

| Version | Description |
|---|---|
| v1.0.0 | Initial Friends Directory application with database integration, CRUD operations, search, sorting, and pagination |

## 14. Future Enhancements

Potential improvements for upcoming versions:

- User authentication and authorization.
- Dashboard with friend statistics.
- Improved UI and responsive design.
- Advanced search and filtering.
- Duplicate email and mobile number validation.
- Unit and integration testing.
- Docker containerization.
- CI/CD integration using Jenkins.
- Application deployment automation.

## 15. Author

**Project:** Friends Directory Application  
**Repository:** https://github.com/prashanth-vst/friends-directory

---

*Friends Directory – Version 1.0.0*
