package org.techhub.controller;

import java.io.IOException;

import org.techhub.service.UserService;
import org.techhub.service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    UserService service =
    new UserServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        deleteEmployee(request, response);
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        deleteEmployee(request, response);
    }

    private void deleteEmployee(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        String employeeId =
        request.getParameter("id");

        if(employeeId == null ||
           employeeId.isEmpty()) {

            response.getWriter().println(
            "Invalid Employee Id");

            return;
        }

        int id =
        Integer.parseInt(employeeId);

        boolean status =
        service.deleteEmployee(id);

        if(status) {

            response.sendRedirect(
            "viewEmployees");

        } else {

            response.getWriter().println(
            "Employee Not Deleted");
        }
    }
}