package com.employee.filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(urlPatterns = {
        "/dashboard.jsp",
        "/employees.jsp",
        "/addEmployee.jsp",
        "/editEmployee.jsp",
        "/ViewEmployeesServlet",
        "/AddEmployeeServlet",
        "/UpdateEmployeeServlet",
        "/DeleteEmployeeServlet",
        "/SearchEmployeeServlet",
        "/EditEmployeeServlet"
})
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        HttpSession session =
                req.getSession(false);

        if (session != null &&
            session.getAttribute("username") != null) {

            chain.doFilter(request, response);

        } else {

            res.sendRedirect("login.jsp");

        }

    }

}