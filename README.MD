# 📚 Book Management System

A Spring Boot web application for managing books and authors with full CRUD operations (Create, Read, Update). Built using Spring Boot, Spring Data JPA, JSP, and H2 Database.

## 🎯 Features

- ➕ **Create** — Add new authors and books through user-friendly forms
- 📖 **Read** — View all authors and books with proper formatting
- ✏️ **Update** — Edit existing author and book details
- 🔗 **Inner Join Query** — Custom JPQL query to display combined book + author data
- ⚠️ **Exception Handling** — Handles data integrity violations
- 🎨 **Responsive UI** — Clean, modern design with CSS styling
- 🗄️ **H2 Database** — Embedded database with sample data

## 🏗️ Tech Stack

- **Backend:** Spring Boot 3.5.14, Spring Data JPA, Hibernate
- **Frontend:** JSP, JSTL, HTML5, CSS3
- **Database:** H2 (file-based)
- **Build Tool:** Maven
- **Testing:** JUnit 5, Mockito
- **Java Version:** 17

## 📁 Project Structure
bookapp/
├── src/main/java/com/bookapp/bookapp/
│   ├── entity/          # Author, Book entities
│   ├── repository/      # JPA repositories with custom queries
│   ├── service/         # Business logic layer
│   ├── controller/      # Spring MVC controllers
│   └── BookappApplication.java
├── src/main/webapp/WEB-INF/views/
│   ├── authors/         # Author JSP pages
│   ├── books/           # Book JSP pages
│   └── index.jsp
├── src/main/resources/
│   ├── static/css/      # Stylesheets
│   ├── application.properties
│   └── data.sql         # Sample data
└── src/test/java/       # Unit tests
## 🚀 How to Run

### Prerequisites
- JDK 17 or higher
- Maven (or use included Maven wrapper)

### Steps

1. Clone the repository:
```bash
git clone <repository-url>
cd bookapp
```

2. Run the application:
```bash
./mvnw spring-boot:run
```

3. Access the application:
- App: http://localhost:8080
- H2 Console: http://localhost:8080/h2-console

## 🗄️ Database

- **JDBC URL:** `jdbc:h2:file:./data/bookdb`
- **Username:** `sa`
- **Password:** *(empty)*

The database is automatically populated with **10 authors** and **10 books** on startup.

## 🧪 Running Tests

```bash
./mvnw test
```

Includes unit tests for repository and service layers using JUnit 5 and Mockito.

## 🔗 Entity Relationship

- **Author** (1) ←→ (N) **Book**
- One Author can have many Books (One-to-Many)
- Each Book belongs to one Author (Many-to-One)

## 📝 Custom Queries

```java
@Query("SELECT b FROM Book b INNER JOIN b.author a")
List<Book> findAllBooksWithAuthors();

@Query("SELECT b.title, b.genre, b.price, a.name, a.country FROM Book b INNER JOIN b.author a")
List<Object[]> findBookAuthorDetails();
```

## 👨‍💻 Author

Built as part of a Spring Boot learning project.

## 📄 License

This project is for educational purposes.