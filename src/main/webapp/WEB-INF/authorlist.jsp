<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Authors</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="container">
    <h2>Authors</h2>
    <div class="nav-counts">${navCounts}</div>

    <c:if test="${not empty successMessage}">
        <div class="msg msg-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="msg msg-error">${errorMessage}</div>
    </c:if>

    <div>
        <a href="${pageContext.request.contextPath}/authors/new" class="btn">Add Author</a>
        <a href="${pageContext.request.contextPath}/" class="btn">Home</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Nationality</th>
            <th>Books</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${authors}" var="a">
            <tr>
                <td>${a.id}</td>
                <td><strong>${a.fullName}</strong></td>
                <td>${a.email}</td>
                <td>${a.nationality}</td>
                <td><span class="nav-counts" style="margin:0">${a.books.size()}</span></td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/authors/edit/${a.id}">Edit</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
