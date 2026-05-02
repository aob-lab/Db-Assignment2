<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>${formTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="container">
    <h2>${formTitle}</h2>
    <c:if test="${not empty errorMessage}">
        <div class="msg msg-error">${errorMessage}</div>
    </c:if>
    <form method="post" action="${pageContext.request.contextPath}${formAction}">
        <div class="form-group">
            <label>Full Name</label>
            <input type="text" name="fullName" value="${author.fullName}" placeholder="Enter full name" required>
        </div>

        <div class="form-group">
            <label>Email</label>
            <input type="email" name="email" value="${author.email}" placeholder="example@domain.com" required>
        </div>

        <div class="form-group">
            <label>Nationality</label>
            <input type="text" name="nationality" value="${author.nationality}" placeholder="e.g. American">
        </div>

        <div>
            <button type="submit" class="btn">Save Author</button>
            <a href="${pageContext.request.contextPath}/authors" class="btn">Back to list</a>
        </div>
    </form>
</div>
</body>
</html>
