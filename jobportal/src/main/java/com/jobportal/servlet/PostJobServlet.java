package com.jobportal.servlet;

import com.jobportal.dao.JobDao;
import com.jobportal.model.Job;
import com.jobportal.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/post_job")
public class PostJobServlet extends HttpServlet {
    private JobDao jobDao = new JobDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"Company".equals(((User) session.getAttribute("user")).getRole())) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String location = request.getParameter("location");
        String salary = request.getParameter("salary");

        Job job = new Job(user.getId(), title, description, location, salary);

        try {
            jobDao.postJob(job);
            response.sendRedirect("company_dashboard.jsp");
        } catch (SQLException e) {
            throw new ServletException("Database error while posting job", e);
        }
    }
}
