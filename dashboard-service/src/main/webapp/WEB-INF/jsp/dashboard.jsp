<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>

<h2>Welcome to the Dashboard</h2>

<hr/>

<p>You are successfully authenticated via JWT Cookie.</p>

<br/>
<form action="/payment" method="get">
    <button type="submit">Go To Payment</button>
</form> <br/>
<form action="http://localhost:9090/logout" method="post">
    <button type="submit">Logout</button>
</form>

</body>
</html>