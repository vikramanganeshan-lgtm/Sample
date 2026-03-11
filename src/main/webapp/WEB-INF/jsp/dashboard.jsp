<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Home</title></head>
<body>
<h2>Home</h2>
<a href="addUser">Add User</a> | <a href="logout">Logout</a>
<h3>Users Added by You:</h3>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Password</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="user" items="${users}">
        <tr>
            <td>${user.id}</td>
            <td>${user.email}</td>
            <td>${user.phone}</td>
            <td>${user.password}</td>

            <td>
                <a href="/editUser/${user.id}">Edit</a>
                <a href="/deleteUser/${user.id}">Delete</a>
            </td>

        </tr>
    </c:forEach>

</table>
</body>
</html>