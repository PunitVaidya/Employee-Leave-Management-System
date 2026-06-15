package org.techhub.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import org.techhub.model.UserModel;
import org.techhub.service.UserService;
import org.techhub.service.UserServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewEmployees")
public class ViewEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    UserService service =
    new UserServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        ArrayList<UserModel> list =
        service.getAllEmployees();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<title>View Employees</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-dark text-white'>");

        out.println("<h2 class='text-center'>All Employees</h2>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<table class='table table-bordered table-hover table-striped'>");

        out.println("<thead class='table-dark'>");

        out.println("<tr>");

        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Role</th>");
        out.println("<th>Delete</th>");

        out.println("</tr>");

        out.println("</thead>");

        out.println("<tbody>");

        if(list.size() > 0) {

            for(UserModel user : list) {

                out.println("<tr>");

                out.println("<td>"+user.getId()+"</td>");

                out.println("<td>"+user.getName()+"</td>");

                out.println("<td>"+user.getEmail()+"</td>");

                out.println("<td>");

                out.println("<span class='badge bg-primary'>");

                out.println(user.getRole());

                out.println("</span>");

                out.println("</td>");

                out.println("<td>");

                out.println("<a href='deleteEmployee?id="
                +user.getId()+
                "' class='btn btn-danger btn-sm'>Delete</a>");

                out.println("</td>");

                out.println("</tr>");
            }

        } else {

            out.println("<tr>");

            out.println("<td colspan='5' class='text-center text-danger'>");

            out.println("No Employees Found");

            out.println("</td>");

            out.println("</tr>");
        }

        out.println("</tbody>");

        out.println("</table>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}