package org.techhub.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.model.DashboardModel;
import org.techhub.service.LeaveService;
import org.techhub.service.LeaveServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // session check

        HttpSession session =
        request.getSession(false);

        if(session == null ||
           session.getAttribute("name") == null) {

            response.sendRedirect("login.html");

            return;
        }

        // logged in admin name

        String name =
        (String)session.getAttribute("name");

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        DashboardModel dashboard =
        service.getDashboardData();

        int totalEmployees =
        dashboard.getTotalEmployees();

        int pendingLeaves =
        dashboard.getPendingLeaves();

        int approvedLeaves =
        dashboard.getApprovedLeaves();

        int rejectedLeaves =
        dashboard.getRejectedLeaves();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");

        out.println("<title>Admin Dashboard</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        // NAVBAR START

        out.println("<nav class='navbar navbar-expand-lg navbar-dark bg-dark'>");

        out.println("<div class='container'>");

        // logo

        out.println("<a class='navbar-brand fw-bold fs-3' href='adminDashboard'>");

        out.println("ADMIN PANEL");

        out.println("</a>");

        // toggle button

        out.println("<button class='navbar-toggler' type='button' data-bs-toggle='collapse' data-bs-target='#navbarNav'>");

        out.println("<span class='navbar-toggler-icon'></span>");

        out.println("</button>");

        // navbar content

        out.println("<div class='collapse navbar-collapse' id='navbarNav'>");

        // left menus

        out.println("<ul class='navbar-nav me-auto'>");

        // dashboard

        out.println("<li class='nav-item'>");

        out.println("<a class='nav-link active' href='adminDashboard'>Dashboard</a>");

        out.println("</li>");

        // employee dropdown

        out.println("<li class='nav-item dropdown'>");

        out.println("<a class='nav-link dropdown-toggle' href='#' role='button' data-bs-toggle='dropdown'>");

        out.println("Employee");

        out.println("</a>");

        out.println("<ul class='dropdown-menu'>");

        out.println("<li>");

        out.println("<a class='dropdown-item' href='viewEmployees'>");

        out.println("View All Employees");

        out.println("</a>");

        out.println("</li>");

        out.println("<li>");

        out.println("<a class='dropdown-item' href='register.html'>");

        out.println("Add Employee");

        out.println("</a>");

        out.println("</li>");

        out.println("</ul>");

        out.println("</li>");

        // leave management dropdown

        out.println("<li class='nav-item dropdown'>");

        out.println("<a class='nav-link dropdown-toggle' href='#' role='button' data-bs-toggle='dropdown'>");

        out.println("Leave Management");

        out.println("</a>");

        out.println("<ul class='dropdown-menu'>");

        // view all leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='viewLeaves'>");

        out.println("View All Leaves");

        out.println("</a>");

        out.println("</li>");

        // pending leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='pendingLeaves'>");

        out.println("Pending Leaves");

        out.println("</a>");

        out.println("</li>");

        // approved leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='approvedLeaves'>");

        out.println("Approved Leaves");

        out.println("</a>");

        out.println("</li>");

        // rejected leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='rejectedLeaves'>");

        out.println("Rejected Leaves");

        out.println("</a>");

        out.println("</li>");

        out.println("</ul>");

        out.println("</li>");

        // search leave

        out.println("<li class='nav-item'>");

        out.println("<a class='nav-link' href='searchLeave'>");

        out.println("Search Leave");

        out.println("</a>");

        out.println("</li>");

        out.println("</ul>");

        // right side welcome + logout

        out.println("<div class='d-flex align-items-center'>");

        out.println("<span class='text-warning fw-bold me-3 fs-5'>");

        out.println("Welcome, "+name);

        out.println("</span>");

        out.println("<a href='logout' class='btn btn-danger'>");

        out.println("Logout");

        out.println("</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</nav>");

        // NAVBAR END

        // DASHBOARD SECTION

        out.println("<div class='container mt-5'>");

        out.println("<h1 class='mb-5'>Admin Dashboard</h1>");

        out.println("<div class='row'>");

        // total employees

        out.println("<div class='col-md-3'>");

        out.println("<div class='card text-white bg-primary mb-3 shadow'>");

        out.println("<div class='card-body'>");

        out.println("<h3>Total Employees</h3>");

        out.println("<h1>"+totalEmployees+"</h1>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        // pending leaves

        out.println("<div class='col-md-3'>");

        out.println("<div class='card text-white bg-warning mb-3 shadow'>");

        out.println("<div class='card-body'>");

        out.println("<h3>Pending Leaves</h3>");

        out.println("<h1>"+pendingLeaves+"</h1>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        // approved leaves

        out.println("<div class='col-md-3'>");

        out.println("<div class='card text-white bg-success mb-3 shadow'>");

        out.println("<div class='card-body'>");

        out.println("<h3>Approved Leaves</h3>");

        out.println("<h1>"+approvedLeaves+"</h1>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        // rejected leaves

        out.println("<div class='col-md-3'>");

        out.println("<div class='card text-white bg-danger mb-3 shadow'>");

        out.println("<div class='card-body'>");

        out.println("<h3>Rejected Leaves</h3>");

        out.println("<h1>"+rejectedLeaves+"</h1>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        // QUICK ACTIONS

        out.println("<div class='mt-5'>");

        out.println("<h2 class='mb-4'>Quick Actions</h2>");

        out.println("<a href='viewLeaves' class='btn btn-dark m-2'>View All Leaves</a>");

        out.println("<a href='pendingLeaves' class='btn btn-warning m-2'>Pending Requests</a>");

        out.println("<a href='approvedLeaves' class='btn btn-success m-2'>Approved Leaves</a>");

        out.println("<a href='rejectedLeaves' class='btn btn-danger m-2'>Rejected Leaves</a>");

        out.println("</div>");

        out.println("</div>");

        // bootstrap js

        out.println("<script src='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js'></script>");

        out.println("</body>");

        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}