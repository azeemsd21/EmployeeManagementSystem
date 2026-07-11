package com.employee.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

@WebServlet("/UpdateEmployeeServlet")
public class UpdateEmployeeServlet extends HttpServlet {

    private EmployeeDAO dao;

    @Override
    public void init() {
        dao = new EmployeeDAO();
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Employee emp = new Employee();

        emp.setId(Integer.parseInt(request.getParameter("id")));
        emp.setEmpId(request.getParameter("empId"));
        emp.setName(request.getParameter("name"));
        emp.setEmail(request.getParameter("email"));
        emp.setPhone(request.getParameter("phone"));
        emp.setDepartment(request.getParameter("department"));
        emp.setDesignation(request.getParameter("designation"));
        emp.setSalary(Double.parseDouble(request.getParameter("salary")));
        emp.setJoiningDate(request.getParameter("joiningDate"));

        if (dao.updateEmployee(emp)) {

            response.sendRedirect("ViewEmployeesServlet");

        } else {

            response.sendRedirect("error.jsp");

        }

    }

}