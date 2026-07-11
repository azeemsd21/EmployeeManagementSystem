<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Admin Login</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

<div class="container">

<h2>Employee Management System</h2>

<h3>Admin Login</h3>

<%

String error=(String)request.getAttribute("error");

if(error!=null){

%>

<p style="color:red;"><%=error%></p>

<%

}

%>

<form action="LoginServlet" method="post">

<label>Username</label>

<input type="text"
name="username"
required>

<label>Password</label>

<input type="password"
name="password"
required>

<br>

<input type="checkbox"
name="remember">

Remember Me

<br><br>

<input type="submit"
value="Login">

</form>

</div>

</body>

</html>