package org.techhub.controller;

import java.io.IOException;
import java.io.PrintWriter;

import org.techhub.model.LeaveModel;
import org.techhub.service.LeaveService;
import org.techhub.service.LeaveServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateLeave")
public class UpdateLeaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
        Integer.parseInt(
        request.getParameter("id"));

        LeaveModel leave =
        service.getLeaveById(id);

        response.setContentType("text/html");

        PrintWriter out =
        response.getWriter();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<meta charset='UTF-8'>");

        out.println("<title>Update Leave</title>");

        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css' rel='stylesheet'>");

        out.println("</head>");

        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");

        out.println("<div class='row justify-content-center'>");

        out.println("<div class='col-md-6'>");

        out.println("<div class='card shadow'>");

        out.println("<div class='card-header bg-primary text-white'>");

        out.println("<h2 class='text-center'>Update Leave</h2>");

        out.println("</div>");

        out.println("<div class='card-body'>");

        out.println("<form action='updateLeave' method='post'>");

        // hidden id

        out.println("<input type='hidden' name='id' value='"
        +leave.getId()+
        "'>");

        // leave type

        out.println("<div class='mb-3'>");

        out.println("<label class='form-label'>Leave Type</label>");

        out.println("<input type='text' name='leaveType' class='form-control' value='"
        +leave.getLeaveType()+
        "' required>");

        out.println("</div>");

        // from date

        out.println("<div class='mb-3'>");

        out.println("<label class='form-label'>From Date</label>");

        out.println("<input type='date' name='fromDate' class='form-control' value='"
        +leave.getFromDate()+
        "' required>");

        out.println("</div>");

        // to date

        out.println("<div class='mb-3'>");

        out.println("<label class='form-label'>To Date</label>");

        out.println("<input type='date' name='toDate' class='form-control' value='"
        +leave.getToDate()+
        "' required>");

        out.println("</div>");

        // reason

        out.println("<div class='mb-3'>");

        out.println("<label class='form-label'>Reason</label>");

        out.println("<textarea name='reason' class='form-control' required>");

        out.println(leave.getReason());

        out.println("</textarea>");

        out.println("</div>");

        // button

        out.println("<div class='text-center'>");

        out.println("<button type='submit' class='btn btn-primary'>");

        out.println("Update Leave");

        out.println("</button>");

        out.println("</div>");

        out.println("</form>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
        Integer.parseInt(
        request.getParameter("id"));

        String leaveType =
        request.getParameter("leaveType");

        String fromDate =
        request.getParameter("fromDate");

        String toDate =
        request.getParameter("toDate");

        String reason =
        request.getParameter("reason");

        LeaveModel model =
        new LeaveModel();

        model.setId(id);

        model.setLeaveType(leaveType);

        model.setFromDate(fromDate);

        model.setToDate(toDate);

        model.setReason(reason);

        boolean status =
        service.updateLeave(model);

        if(status) {

            response.sendRedirect(
            "myLeaves");

        } else {

            response.getWriter().println(
            "Leave Update Failed");
        }
    }
}