package org.techhub.controller;

import java.io.IOException;

import org.techhub.service.LeaveService;
import org.techhub.service.LeaveServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/approveLeave")
public class ApproveLeaveServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    LeaveService service =
    new LeaveServiceImpl();
    
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doPost(request, response);
    }


    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String leaveId =
        request.getParameter("id");

        if(leaveId == null ||
           leaveId.isEmpty()) {

            response.getWriter().println(
            "Invalid Leave Id");

            return;
        }

        int id =
        Integer.parseInt(leaveId);

        boolean status =
        service.approveLeave(id);

        if(status) {

            response.sendRedirect(
            "viewLeaves");

        } else {

            response.getWriter().println(
            "Leave Approval Failed");
        }
    }
}