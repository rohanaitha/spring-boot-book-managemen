<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books with Authors (Inner Join)</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>🔗 Books with Authors (INNER JOIN)</h1>
            <a href="${pageContext.request.contextPath}/" class="btn btn-back">⬅ Home</a>
        </header>

        <p class="info-text">
            This data is fetched using a custom <strong>INNER JOIN</strong> JPQL query 
            between the <code>Book</code> and <code>Author</code> entities.
        </p>

        <table class="data-table">
            <thead>
                <tr>
                    <th>Book Title</th>
                    <th>Genre</th>
                    <th>Price (₹)</th>
                    <th>Author Name</th>
                    <th>Country</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="row" items="${details}">
                    <tr>
                        <td>${row[0]}</td>
                        <td>${row[1]}</td>
                        <td>${row[2]}</td>
                        <td>${row[3]}</td>
                        <td>${row[4]}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty details}">
                    <tr><td colspan="5" class="empty">No data found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>