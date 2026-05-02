<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="container">
    <h2>Books</h2>
    <div class="nav-counts">${navCounts}</div>

    <c:if test="${not empty successMessage}">
        <div class="msg msg-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="msg msg-error">${errorMessage}</div>
    </c:if>

    <div>
        <a href="${pageContext.request.contextPath}/books/new" class="btn">Add Book</a>
        <a href="${pageContext.request.contextPath}/" class="btn">Home</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>ISBN</th>
            <th>Year</th>
            <th>Price</th>
            <th>Author</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${books}" var="b">
            <tr>
                <td>${b.id}</td>
                <td><strong>${b.title}</strong></td>
                <td><code style="background:#f1f5f9;padding:2px 4px;border-radius:4px">${b.isbn}</code></td>
                <td>${b.publishedYear}</td>
                <td style="font-weight:600;color:#059669">$${b.price}</td>
                <td>${b.author.fullName}</td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/books/edit/${b.id}">Edit</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
