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

@WebServlet("/viewLeaves")
public class ViewLeaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        ArrayList<LeaveModel> list =
        service.viewLeaves();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<title>View Leaves</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-dark text-white'>");

        out.println("<h3 class='text-center'>All Leave Applications</h3>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<table class='table table-bordered table-hover table-striped'>");

        out.println("<thead class='table-dark'>");

        out.println("<tr>");

        out.println("<th>ID</th>");
        out.println("<th>User ID</th>");
        out.println("<th>Employee Name</th>");
        out.println("<th>Leave Type</th>");
        out.println("<th>From Date</th>");
        out.println("<th>To Date</th>");
        out.println("<th>Reason</th>");
        out.println("<th>Status</th>");
        out.println("<th>Applied At</th>");
        out.println("<th>Approve</th>");
        out.println("<th>Reject</th>");
        out.println("<th>Delete</th>");

        out.println("</tr>");

        out.println("</thead>");

        out.println("<tbody>");

        if(list != null &&
           list.size() > 0) {

            for(LeaveModel leave : list) {

                out.println("<tr>");

                out.println("<td>"+leave.getId()+"</td>");

                out.println("<td>"+leave.getUserId()+"</td>");

                out.println("<td>"+leave.getEmployeeName()+"</td>");

                out.println("<td>"+leave.getLeaveType()+"</td>");

                out.println("<td>"+leave.getFromDate()+"</td>");

                out.println("<td>"+leave.getToDate()+"</td>");

                out.println("<td>"+leave.getReason()+"</td>");

                String status =
                leave.getStatus();

                if(status.equals("Pending")) {

                    out.println("<td><span class='badge bg-warning text-dark'>Pending</span></td>");

                } else if(status.equals("Approved")) {

                    out.println("<td><span class='badge bg-success'>Approved</span></td>");

                } else {

                    out.println("<td><span class='badge bg-danger'>Rejected</span></td>");
                }

                out.println("<td>"+leave.getAppliedAt()+"</td>");

                out.println("<td>");

                out.println("<a href='approveLeave?id="
                +leave.getId()+
                "' class='btn btn-success btn-sm'>Approve</a>");

                out.println("</td>");

                out.println("<td>");

                out.println("<a href='rejectLeave?id="
                +leave.getId()+
                "' class='btn btn-warning btn-sm'>Reject</a>");

                out.println("</td>");

                out.println("<td>");

                out.println("<a href='deleteLeave?id="
                +leave.getId()+
                "' class='btn btn-danger btn-sm'>Delete</a>");

                out.println("</td>");

                out.println("</tr>");
            }

        } else {

            out.println("<tr>");

            out.println("<td colspan='12' class='text-center text-danger'>");

            out.println("No Leave Applications Found");

            out.println("</td>");

            out.println("</tr>");
        }

        out.println("</tbody>");

        out.println("</table>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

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