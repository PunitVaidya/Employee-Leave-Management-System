package org.techhub.controller;

import java.io.IOException;

import org.techhub.model.LeaveModel;
import org.techhub.service.LeaveService;
import org.techhub.service.LeaveServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/applyLeave")
public class ApplyLeaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();

    protected void doPost(HttpServletRequest request,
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
        (Integer) session.getAttribute("userId");

        String leaveType =
        request.getParameter("leave-type");

        String fromDate =
        request.getParameter("start-date");

        String toDate =
        request.getParameter("end-date");

        String reason =
        request.getParameter("reason");

        LeaveModel model =
        new LeaveModel();

        model.setUserId(userId);

        model.setLeaveType(leaveType);

        model.setFromDate(fromDate);

        model.setToDate(toDate);

        model.setReason(reason);

        boolean status =
        service.applyLeave(model);

        if(status) {

            response.sendRedirect(
            "employeeDashboard");
        }
        else {

            response.getWriter().println(
            "Leave Application Failed");
        }
    }
}