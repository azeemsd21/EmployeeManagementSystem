package com.employee.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.employee.dao.EmployeeDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private EmployeeDAO dao;

    @Override
    public void init() {
        dao = new EmployeeDAO();
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String remember = request.getParameter("remember");

        boolean status = dao.validateAdmin(username, password);

        if (status) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            if (remember != null) {

                Cookie cookie = new Cookie("username", username);

                cookie.setMaxAge(60 * 60 * 24 * 7);

                response.addCookie(cookie);

            }

            response.sendRedirect("dashboard.jsp");

        } else {

            request.setAttribute("error",
                    "Invalid Username or Password");

            request.getRequestDispatcher("login.jsp")
                    .forward(request, response);

        }

    }

}