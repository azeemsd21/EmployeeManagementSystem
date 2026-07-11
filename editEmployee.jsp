<%@page contentType="text/html"%>

<!DOCTYPE html>

<html>
  <head>
    <title>Edit Employee</title>

    <link rel="stylesheet" href="css/style.css" />
  </head>

  <body>
    <div class="container">
      <h2>Edit Employee</h2>

      <form action="UpdateEmployeeServlet" method="post">
        <input type="hidden" name="id" value="${employee.id}" />

        Employee ID

        <input type="text" name="empId" value="${employee.empId}" required />

        Name

        <input type="text" name="name" value="${employee.name}" required />

        Email

        <input type="email" name="email" value="${employee.email}" />

        Phone

        <input type="text" name="phone" value="${employee.phone}" />

        Department

        <input type="text" name="department" value="${employee.department}" />

        Designation

        <input type="text" name="designation" value="${employee.designation}" />

        Salary

        <input
          type="number"
          step="0.01"
          name="salary"
          value="${employee.salary}"
        />

        Joining Date

        <input type="date" name="joiningDate" value="${employee.joiningDate}" />

        <br /><br />

        <input type="submit" value="Update Employee" />
      </form>
    </div>
  </body>
</html>
