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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    UserService service =
    new UserServiceImpl();

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name =
        request.getParameter("name");

        String email =
        request.getParameter("email");

        String password =
        request.getParameter("password");

        String role =
        request.getParameter("role");

        UserModel model =
        new UserModel();

        model.setName(name);

        model.setEmail(email);

        model.setPassword(password);

        model.setRole(role);

        boolean status =
        service.registerUser(model);

        if(status) {

            if(role.equals("admin")) {

                response.sendRedirect(
                "adminDashboard");

            } else if(role.equals("employee")) {

                response.sendRedirect(
                "employeeDashboard");
            }

        } else {

            response.getWriter().println(
            "Registration Failed");
        }
    }
}