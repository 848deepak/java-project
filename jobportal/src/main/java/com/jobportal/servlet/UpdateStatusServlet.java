package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/update_status")
public class UpdateStatusServlet extends HttpServlet {
    private ApplicationDao applicationDao = new ApplicationDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int applicationId = Integer.parseInt(request.getParameter("applicationId"));
        String status = request.getParameter("status");

        String jobId = request.getParameter("jobId");

        try {
            applicationDao.updateApplicationStatus(applicationId, status);
            if (jobId != null && !jobId.isEmpty()) {
                response.sendRedirect("view_applicants.jsp?jobId=" + jobId);
            } else {
                response.sendRedirect("admin_dashboard.jsp");
            }
        } catch (SQLException e) {
            throw new ServletException("Database error while updating status", e);
        }
    }
}
