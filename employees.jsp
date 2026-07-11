<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Employees</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

<div class="container">

<h2>Employee Management System</h2>

<hr>

<a href="dashboard.jsp">Dashboard</a> |
<a href="addEmployee.jsp">Add Employee</a> |
<a href="LogoutServlet">Logout</a>

<hr>

<form action="SearchEmployeeServlet" method="get">

<input type="text"
name="keyword"
placeholder="Search by Employee ID or Name">

<input type="submit"
value="Search">

</form>

<br>

<table>

<tr>

<th>ID</th>
<th>Employee ID</th>
<th>Name</th>
<th>Email</th>
<th>Phone</th>
<th>Department</th>
<th>Designation</th>
<th>Salary</th>
<th>Joining Date</th>
<th>Action</th>

</tr>

<c:forEach items="${list}" var="emp">

<tr>

<td>${emp.id}</td>

<td>${emp.empId}</td>

<td>${emp.name}</td>

<td>${emp.email}</td>

<td>${emp.phone}</td>

<td>${emp.department}</td>

<td>${emp.designation}</td>

<td>${emp.salary}</td>

<td>${emp.joiningDate}</td>

<td>

<a href="EditEmployeeServlet?id=${emp.id}">

Edit

</a>

|

<a href="DeleteEmployeeServlet?id=${emp.id}"
onclick="return confirm('Delete Employee?')">

Delete

</a>

</td>

</tr>

</c:forEach>

</table>

</div>

</body>

</html>