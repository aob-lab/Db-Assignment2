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
            <label>Title</label>
            <input type="text" name="title" value="${book.title}" placeholder="Book title" required>
        </div>

        <div class="form-group">
            <label>ISBN</label>
            <input type="text" name="isbn" value="${book.isbn}" placeholder="e.g. 978..." required>
        </div>

        <div class="form-group">
            <label>Published Year</label>
            <input type="number" name="publishedYear" value="${book.publishedYear}" required>
        </div>

        <div class="form-group">
            <label>Price ($)</label>
            <input type="number" step="0.01" name="price" value="${book.price}" required>
        </div>

        <div class="form-group">
            <label>Author</label>
            <select name="authorId" required>
                <option value="">-- select --</option>
                <c:forEach items="${authors}" var="a">
                    <option value="${a.id}" <c:if test="${book.author != null && book.author.id == a.id}">selected</c:if>>
                            ${a.fullName}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div>
            <button type="submit" class="btn">Save Book</button>
            <a href="${pageContext.request.contextPath}/books" class="btn">Back to list</a>
        </div>
    </form>
</div>
</body>
</html>
