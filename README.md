# Library Management System

## About the Project

This is a Library Management System built using Spring Boot and MySQL. The application manages authors, books, members, and book issue records through REST APIs.

This project helped me learn and apply core backend development concepts such as REST API development, DTOs, Validation, Exception Handling, Pagination, Search Functionality, and JPA Entity Relationships.

---

## Features

### Author Management

* Add Author
* Get Author by ID
* Get All Authors
* Update Author
* Delete Author
* Search Authors by Name

### Book Management

* Add Book
* Get Book by ID
* Get All Books
* Update Book
* Delete Book
* Search Books by Title

### Member Management

* Add Member
* Get Member by ID
* Get All Members
* Update Member
* Delete Member

### Issue Record Management

* Issue Books to Members
* Return Issued Books
* View Issue Records
* Track Book Availability

---

## Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* MapStruct
* Jakarta Validation

---

## Concepts Implemented

* REST APIs
* CRUD Operations
* Layered Architecture
* DTO Pattern
* Entity Relationships
* Custom Exceptions
* Global Exception Handling
* Validation
* Pagination
* Search Functionality
* MapStruct Mapping

---

## Project Structure

```text
controller
service
repository
entity
dto
mapper
exception
```

---

## API Endpoints

### Author APIs

```http
POST   /authors
GET    /authors
GET    /authors/{id}
PUT    /authors/{id}
DELETE /authors/{id}
```

### Book APIs

```http
POST   /books
GET    /books
GET    /books/{id}
PUT    /books/{id}
DELETE /books/{id}
```

### Member APIs

```http
POST   /members
GET    /members
GET    /members/{id}
PUT    /members/{id}
DELETE /members/{id}
```

### Issue Record APIs

```http
POST   /IssueBook
GET    /IssueRecord
GET    /IssueRecord/{id}
PUT    /IssueRecord/return/{id}
```

---

## Pagination Example

```http
GET /books?page=0&size=5
```

---

## Search Examples

```http
GET /authors/search?name=martin

GET /books/search?title=java
```

---

## How to Run the Project

### Clone the Repository

```bash
git clone https://github.com/your-username/library-management-system.git
```

### Configure Database

Update the database details in `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_management
spring.datasource.username=root
spring.datasource.password=your_password
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

---

## Future Improvements

* Spring Security
* JWT Authentication
* Role-Based Access Control (RBAC)
* Swagger/OpenAPI Documentation
* Unit Testing using JUnit and Mockito
* Docker Support
* Fine Management System
* Book Reservation System

---

## What I Learned

Through this project, I learned:

* Spring Boot Development
* REST API Design
* DTOs and MapStruct
* Validation
* Exception Handling
* Pagination
* Search APIs
* JPA and Hibernate
* MySQL Integration
* Layered Architecture

---

## Author

**Rohan Mehrotra**
