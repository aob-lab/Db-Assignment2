<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Home</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="container">
    <h2>Library Management</h2>
    <div class="nav-counts">${navCounts}</div>
    <div>
        <a href="${pageContext.request.contextPath}/authors" class="btn">Manage Authors</a>
        <a href="${pageContext.request.contextPath}/books" class="btn">Manage Books</a>
    </div>
</div>
</body>
</html>
