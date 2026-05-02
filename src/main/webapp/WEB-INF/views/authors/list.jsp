<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Authors</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>👤 All Authors</h1>
            <a href="${pageContext.request.contextPath}/" class="btn btn-back">⬅ Home</a>
        </header>

        <div class="action-bar">
            <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">+ Add New Author</a>
        </div>

        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Country</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="author" items="${authors}">
                    <tr>
                        <td>${author.id}</td>
                        <td>${author.name}</td>
                        <td>${author.email}</td>
                        <td>${author.country}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" class="btn btn-edit">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty authors}">
                    <tr><td colspan="5" class="empty">No authors found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>