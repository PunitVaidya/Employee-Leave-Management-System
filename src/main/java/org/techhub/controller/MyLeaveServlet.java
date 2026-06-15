package org.techhub.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import org.techhub.model.LeaveModel;
import org.techhub.service.LeaveService;
import org.techhub.service.LeaveServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/myLeaves")
public class MyLeaveServlet extends HttpServlet {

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
           session.getAttribute("userId") == null) {

            response.sendRedirect("login.html");

            return;
        }

        // logged in employee id

        int userId =
        (Integer)session.getAttribute("userId");

        // fetch leaves

        ArrayList<LeaveModel> list =
        service.myLeaves(userId);

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        // HTML START

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");

        out.println("<title>My Leaves</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-dark text-white'>");

        out.println("<h1 class='text-center'>My Leaves</h1>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<table class='table table-bordered table-hover table-striped'>");

        // table header

        out.println("<thead class='table-dark'>");

        out.println("<tr>");

        out.println("<th>ID</th>");

        out.println("<th>Leave Type</th>");

        out.println("<th>From Date</th>");

        out.println("<th>To Date</th>");

        out.println("<th>Reason</th>");

        out.println("<th>Status</th>");

        out.println("<th>Applied At</th>");

        out.println("<th>Update</th>");

        out.println("</tr>");

        out.println("</thead>");

        // table body

        out.println("<tbody>");

        if(list != null &&
           list.size() > 0) {

            for(LeaveModel leave : list) {

                out.println("<tr>");

                // id

                out.println("<td>");

                out.println(leave.getId());

                out.println("</td>");

                // leave type

                out.println("<td>");

                out.println(leave.getLeaveType());

                out.println("</td>");

                // from date

                out.println("<td>");

                out.println(leave.getFromDate());

                out.println("</td>");

                // to date

                out.println("<td>");

                out.println(leave.getToDate());

                out.println("</td>");

                // reason

                out.println("<td>");

                out.println(leave.getReason());

                out.println("</td>");

                // status badge

                String status =
                leave.getStatus();

                out.println("<td>");

                if(status.equals("Pending")) {

                    out.println("<span class='badge bg-warning text-dark'>");

                    out.println("Pending");

                    out.println("</span>");

                } else if(status.equals("Approved")) {

                    out.println("<span class='badge bg-success'>");

                    out.println("Approved");

                    out.println("</span>");

                } else {

                    out.println("<span class='badge bg-danger'>");

                    out.println("Rejected");

                    out.println("</span>");
                }

                out.println("</td>");

                // applied at

                out.println("<td>");

                out.println(leave.getAppliedAt());

                out.println("</td>");

                // update button

                out.println("<td>");

                out.println("<a href='updateLeave?id="
                +leave.getId()+
                "' class='btn btn-primary btn-sm'>");

                out.println("Update");

                out.println("</a>");

                out.println("</td>");

                out.println("</tr>");
            }

        } else {

            out.println("<tr>");

            out.println("<td colspan='8' class='text-center text-danger'>");

            out.println("No Leaves Found");

            out.println("</td>");

            out.println("</tr>");
        }

        out.println("</tbody>");

        out.println("</table>");

        out.println("</div>");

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