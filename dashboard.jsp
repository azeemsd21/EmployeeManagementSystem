<%@ page contentType="text/html;charset=UTF-8"%>

<%

String username=(String)session.getAttribute("username");

if(username==null){

response.sendRedirect("login.jsp");

return;

}

%>

<!DOCTYPE html>

<html>

<head>

<title>Dashboard</title>

<link rel="stylesheet"
href="css/style.css">

</head>

<body>

<div class="container">

<h2>Welcome <%=username%></h2>

<hr>

<h3>Employee Management System</h3>

<p>

<a href="ViewEmployeesServlet">View Employees</a>

</p>

<p>

<a href="addEmployee.jsp">Add Employee</a>

</p>

<p>

<a href="LogoutServlet">Logout</a>

</p>

</div>

</body>

</html>