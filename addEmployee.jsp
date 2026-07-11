<!DOCTYPE html>

<html>
  <head>
    <title>Add Employee</title>

    <link rel="stylesheet" href="css/style.css" />
  </head>

  <body>
    <div class="container">
      <h2>Add Employee</h2>

      <hr />

      <form action="AddEmployeeServlet" method="post">
        Employee ID

        <input type="text" name="empId" required />

        Name

        <input type="text" name="name" required />

        Email

        <input type="email" name="email" />

        Phone

        <input type="text" name="phone" />

        Department

        <input type="text" name="department" />

        Designation

        <input type="text" name="designation" />

        Salary

        <input type="number" step="0.01" name="salary" />

        Joining Date

        <input type="date" name="joiningDate" />

        <input type="submit" value="Save Employee" />
      </form>
    </div>
  </body>
</html>
