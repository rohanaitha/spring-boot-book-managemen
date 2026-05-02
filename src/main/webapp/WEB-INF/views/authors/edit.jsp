<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Author</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>✏️ Edit Author</h1>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-back">⬅ Back to List</a>
        </header>

        <c:if test="${not empty error}">
            <div class="error-msg">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/authors/update/${author.id}" method="post" class="form-box">
            <div class="form-group">
                <label>ID:</label>
                <input type="text" value="${author.id}" disabled>
            </div>

            <div class="form-group">
                <label for="name">Name:</label>
                <input type="text" id="name" name="name" value="${author.name}" required>
            </div>

            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" value="${author.email}" required>
            </div>

            <div class="form-group">
                <label for="country">Country:</label>
                <input type="text" id="country" name="country" value="${author.country}">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-success">Update Author</button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-cancel">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>