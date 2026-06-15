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

@WebServlet("/employeeDashboard")
public class EmployeeDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        // session check

        HttpSession session =
        request.getSession(false);

        if(session == null ||
           session.getAttribute("userId") == null) {

            response.sendRedirect("login.html");

            return;
        }

        // logged in employee id

        int userId =
        (Integer)session.getAttribute("userId");

        // logged in employee name

        String name =
        (String)session.getAttribute("name");

        // dashboard data

        DashboardModel dashboard =
        service.getEmployeeDashboardData(userId);

        int totalLeaves =
        dashboard.getTotalLeaves();

        int pendingLeaves =
        dashboard.getPendingLeaves();

        int approvedLeaves =
        dashboard.getApprovedLeaves();

        int rejectedLeaves =
        dashboard.getRejectedLeaves();

        // HTML START

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");

        out.println("<title>Employee Dashboard</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        // NAVBAR START

        out.println("<nav class='navbar navbar-expand-lg navbar-dark bg-primary'>");

        out.println("<div class='container'>");

        // logo

        out.println("<a class='navbar-brand fw-bold fs-3' href='employeeDashboard'>");

        out.println("EMPLOYEE PANEL");

        out.println("</a>");

        // toggle button

        out.println("<button class='navbar-toggler' type='button' data-bs-toggle='collapse' data-bs-target='#navbarNav'>");

        out.println("<span class='navbar-toggler-icon'></span>");

        out.println("</button>");

        // navbar content

        out.println("<div class='collapse navbar-collapse' id='navbarNav'>");

        // left menu

        out.println("<ul class='navbar-nav me-auto'>");

        // dashboard

        out.println("<li class='nav-item'>");

        out.println("<a class='nav-link active' href='employeeDashboard'>");

        out.println("Dashboard");

        out.println("</a>");

        out.println("</li>");

        // leave dropdown

        out.println("<li class='nav-item dropdown'>");

        out.println("<a class='nav-link dropdown-toggle' href='#' role='button' data-bs-toggle='dropdown'>");

        out.println("Leave");

        out.println("</a>");

        out.println("<ul class='dropdown-menu'>");

        // apply leave

        out.println("<li>");

        out.println("<a class='dropdown-item' href='applyLeave.html'>");

        out.println("Apply Leave");

        out.println("</a>");

        out.println("</li>");

        // my leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='myLeaves'>");

        out.println("My Leaves");

        out.println("</a>");

        out.println("</li>");

        // pending leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='myPendingLeaves'>");

        out.println("Pending Leaves");

        out.println("</a>");

        out.println("</li>");

        // approved leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='myApprovedLeaves'>");

        out.println("Approved Leaves");

        out.println("</a>");

        out.println("</li>");

        // rejected leaves

        out.println("<li>");

        out.println("<a class='dropdown-item' href='myRejectedLeaves'>");

        out.println("Rejected Leaves");

        out.println("</a>");

        out.println("</li>");

        out.println("</ul>");

        out.println("</li>");

        out.println("</ul>");

        // welcome + logout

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

        out.println("<h1 class='mb-5'>Employee Dashboard</h1>");

        out.println("<div class='row'>");

        // total leaves

        out.println("<div class='col-md-3'>");

        out.println("<div class='card text-white bg-info mb-3 shadow'>");

        out.println("<div class='card-body'>");

        out.println("<h3>Total Leaves</h3>");

        out.println("<h1>"+totalLeaves+"</h1>");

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

        out.println("<a href='applyLeave.html' class='btn btn-primary m-2'>Apply Leave</a>");

        out.println("<a href='myLeaves' class='btn btn-dark m-2'>My Leaves</a>");

        out.println("<a href='myPendingLeaves' class='btn btn-warning m-2'>Pending Leaves</a>");

        out.println("<a href='myApprovedLeaves' class='btn btn-success m-2'>Approved Leaves</a>");

        out.println("<a href='myRejectedLeaves' class='btn btn-danger m-2'>Rejected Leaves</a>");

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