<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 8/13/2025
  Time: 5:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm Dự Án</title>
    <link rel="stylesheet" href="../css/add-style.css">

</head>
<body>
<div class="container">
    <div class="header">
        <h1>Thêm Dự Án</h1>
    </div>

    <div class="form-content">
        <form method="post" action="/projects">
            <div class="form-group">
                <label for="name">Name:</label>
                <input type="text" id="name" name="name">
                <c:if test="${not empty error}">
                    <p style="color: red">${error}</p>
                </c:if>
            </div>
            <div class="form-group">
                <label for="descriptions">Descriptions:</label>
                <textarea id="descriptions" name="descriptions"></textarea>
            </div>

            <div class="form-group">
                <label for="image-url">Image URL:</label>
                <input type="url" id="image-url" name="image">
            </div>
            <button type="submit" class="submit-btn">Thêm dự án</button>
        </form>
    </div>
</div>
</body>
</html>