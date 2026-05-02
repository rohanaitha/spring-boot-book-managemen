<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Books</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>📖 All Books</h1>
            <a href="${pageContext.request.contextPath}/" class="btn btn-back">⬅ Home</a>
        </header>

        <div class="action-bar">
            <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add New Book</a>
            <a href="${pageContext.request.contextPath}/books/joined" class="btn btn-success">View Joined Data</a>
        </div>

        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Price (₹)</th>
                    <th>Year</th>
                    <th>Author</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="book" items="${books}">
                    <tr>
                        <td>${book.id}</td>
                        <td>${book.title}</td>
                        <td>${book.genre}</td>
                        <td>${book.price}</td>
                        <td>${book.publishedYear}</td>
                        <td>${book.author.name}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/books/edit/${book.id}" class="btn btn-edit">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty books}">
                    <tr><td colspan="7" class="empty">No books found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>