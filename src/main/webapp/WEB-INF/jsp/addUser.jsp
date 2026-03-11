<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Add User</title></head>
<body>
<h2>Add User</h2>
<form action="addUser" method="post">
    <label>Email:</label><br>
    <input type="email" name="email" required><br><br>
    <label>Phone:</label><br>
    <input type="text" name="phone" required><br><br>
    <label>Password:</label><br>
    <input type="password" name="password" required><br><br>
    <button type="submit">Add User</button>
</form>
<br>
<a href="dashboard">Back to Home</a>
</body>
</html>