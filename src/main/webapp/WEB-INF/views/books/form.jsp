<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add New Book</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>➕ Add New Book</h1>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-back">⬅ Back to List</a>
        </header>

        <c:if test="${not empty error}">
            <div class="error-msg">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/books/save" method="post" class="form-box">
            <div class="form-group">
                <label for="title">Title:</label>
                <input type="text" id="title" name="title" value="${book.title}" required>
            </div>

            <div class="form-group">
                <label for="genre">Genre:</label>
                <input type="text" id="genre" name="genre" value="${book.genre}">
            </div>

            <div class="form-group">
                <label for="price">Price (₹):</label>
                <input type="number" step="0.01" id="price" name="price" value="${book.price}" required>
            </div>

            <div class="form-group">
                <label for="publishedYear">Published Year:</label>
                <input type="number" id="publishedYear" name="publishedYear" value="${book.publishedYear}" required>
            </div>

            <div class="form-group">
                <label for="author">Author:</label>
                <select id="author" name="author.id" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}">${a.name}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Save Book</button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-cancel">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>