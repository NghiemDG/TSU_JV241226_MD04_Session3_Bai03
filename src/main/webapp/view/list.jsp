<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 8/8/2025
  Time: 12:49 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách dự án</title>
    <link rel="stylesheet" href="../css/list-style.css">
</head>
<body>
<div class="container">
    <a href="/projects?action=add" class="add-btn">Thêm mới dự án</a>
    <h1 class="title">Danh sách dự án</h1>
    <table class="project-table">
        <thead>
        <tr>
            <th class="id-col">ID</th>
            <th class="name-col">Name</th>
            <th class="desc-col">Descriptions</th>
            <th class="image-col">Image</th>
            <th class="action-col">Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${projects}" var="pro" varStatus="varStt">
            <tr>
                <td class="id-col">${varStt.index +1}</td>
                <td>${pro.name}</td>
                <td>${pro.description}</td>
                <td class="image-col">
                    <img src="${pro.image}"
                         alt="${pro.name}" class="project-image">
                </td>
                <td>
                    <div class="action-buttons">
                        <a href="#" class="edit-btn">Chỉnh sửa</a>
                        <a onclick="return confirm('Bạn có chắc muốn xóa dự án ${pro.name} không')" href="/projects?action=delete&id=${pro.id}" class="delete-btn">Xóa</a>
                    </div>
                </td>
            </tr>
        </c:forEach>

        </tbody>
    </table>
</div>
</body>
</html>