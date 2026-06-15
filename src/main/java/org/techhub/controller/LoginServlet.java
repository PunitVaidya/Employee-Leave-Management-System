package org.techhub.controller;

import java.io.IOException;

import org.techhub.model.UserModel;
import org.techhub.service.UserService;
import org.techhub.service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    UserService service =
    new UserServiceImpl();

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email =
        request.getParameter("email");

        String password =
        request.getParameter("password");

        UserModel user =
        service.loginUser(
        email,
        password);

        if(user != null) {

            HttpSession session =
            request.getSession();

            session.setAttribute(
            "userId",
            user.getId());

            session.setAttribute(
            "role",
            user.getRole());

            session.setAttribute(
            "email",
            user.getEmail());

            session.setAttribute(
            "name",
            user.getName());

            if(user.getRole()
                   .equals("admin")) {

                response.sendRedirect(
                "adminDashboard");

            } else if(user.getRole()
                          .equals("employee")) {

                response.sendRedirect(
                "employeeDashboard");
            }

        } else {

            response.getWriter().println(
            "<h2 style='color:red;text-align:center;'>Login Failed</h2>");
        }
    }
}