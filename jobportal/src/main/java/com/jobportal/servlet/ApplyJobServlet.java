package com.jobportal.servlet;

import com.jobportal.dao.ApplicationDao;
import com.jobportal.model.Application;
import com.jobportal.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/apply_job")
public class ApplyJobServlet extends HttpServlet {
    private ApplicationDao applicationDao = new ApplicationDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"Applicant".equals(((User) session.getAttribute("user")).getRole())) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        int jobId = Integer.parseInt(request.getParameter("jobId"));
        String coverLetter = request.getParameter("coverLetter");
        int experience = Integer.parseInt(request.getParameter("experience"));
        String skills = request.getParameter("skills");
        String resumeUrl = request.getParameter("resumeUrl");

        Application application = new Application(jobId, user.getId());
        application.setCoverLetter(coverLetter);
        application.setExperience(experience);
        application.setSkills(skills);
        application.setResumeUrl(resumeUrl);

        try {
            applicationDao.applyForJob(application);
            session.setAttribute("successMessage", "Application submitted successfully!");
            response.sendRedirect("applicant_dashboard.jsp");
        } catch (SQLException e) {
            throw new ServletException("Database error while applying for job", e);
        }
    }
}
