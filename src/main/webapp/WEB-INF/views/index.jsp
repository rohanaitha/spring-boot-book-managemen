<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Management System</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book Management System</h1>
            <p class="subtitle">Manage your books and authors with ease</p>
        </header>

        <div class="home-cards">
            <div class="card">
                <h2>👤 Authors</h2>
                <p>Manage author records — add, view, and update author information.</p>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-primary">Manage Authors</a>
            </div>

            <div class="card">
                <h2>📖 Books</h2>
                <p>Manage your book collection — add, view, and update book details.</p>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Manage Books</a>
            </div>

            <div class="card">
                <h2>🔗 Books with Authors</h2>
                <p>View combined data of books and their authors using INNER JOIN query.</p>
                <a href="${pageContext.request.contextPath}/books/joined" class="btn btn-success">View Joined Data</a>
            </div>
        </div>

        <footer>
            <p>Spring Boot Project | JPA + JSP + H2 Database</p>
        </footer>
    </div>
</body>
</html>