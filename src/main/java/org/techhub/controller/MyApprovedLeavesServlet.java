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

@WebServlet("/myApprovedLeaves")
public class MyApprovedLeavesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
        request.getSession(false);

        if(session == null ||
           session.getAttribute("userId") == null) {

            response.sendRedirect("login.html");

            return;
        }

        int userId =
        (Integer)session.getAttribute("userId");

        ArrayList<LeaveModel> list =
        service.myApprovedLeaves(userId);

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<title>My Approved Leaves</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-success text-white'>");

        out.println("<h2 class='text-center'>My Approved Leaves</h2>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<table class='table table-bordered table-hover table-striped'>");

        out.println("<thead class='table-dark'>");

        out.println("<tr>");

        out.println("<th>ID</th>");
        out.println("<th>Leave Type</th>");
        out.println("<th>From Date</th>");
        out.println("<th>To Date</th>");
        out.println("<th>Reason</th>");
        out.println("<th>Status</th>");

        out.println("</tr>");

        out.println("</thead>");

        out.println("<tbody>");

        if(list != null &&
           list.size() > 0) {

            for(LeaveModel leave : list) {

                out.println("<tr>");

                out.println("<td>"+leave.getId()+"</td>");

                out.println("<td>"+leave.getLeaveType()+"</td>");

                out.println("<td>"+leave.getFromDate()+"</td>");

                out.println("<td>"+leave.getToDate()+"</td>");

                out.println("<td>"+leave.getReason()+"</td>");

                out.println("<td>");

                out.println("<span class='badge bg-success'>");

                out.println(leave.getStatus());

                out.println("</span>");

                out.println("</td>");

                out.println("</tr>");
            }

        } else {

            out.println("<tr>");

            out.println("<td colspan='6' class='text-center text-danger'>");

            out.println("No Approved Leaves Found");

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