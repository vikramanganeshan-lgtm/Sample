<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Edit User</h2>

<form action="/updateUser" method="post">

    <input type="hidden" name="id" value="${user.id}"/>
    Email:
    <input type="text" name="email" value="${user.email}"/>
    <br><br>
    Phone:
    <input type="text" name="phone" value="${user.phone}"/>
    <br><br>
    Password:
    <input type="text" name="password" value="${user.password}"/>
    <br><br>
    <button type="submit">Update</button>

</form>
</body>
</html>