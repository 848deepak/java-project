package com.jobportal.servlet;

import com.jobportal.dao.JobDao;
import com.jobportal.dao.UserDao;
import com.jobportal.model.Job;
import com.jobportal.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/seed-db")
public class SeedDbServlet extends HttpServlet {
    private UserDao userDao = new UserDao();
    private JobDao jobDao = new JobDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // 1. Create a sample company user
            User company = userDao.getUserByEmail("company@example.com");
            if (company == null) {
                company = new User("Demo Company", "company@example.com", "admin123@", "Company");
                userDao.registerUser(company);
                company = userDao.getUserByEmail("company@example.com"); // Re-fetch to get the ID
            }

            // 2. Create sample jobs for the company
            if (company != null) {
                Job job1 = new Job(company.getId(), "Frontend Developer", "Build beautiful and responsive user interfaces.", "New York, NY", "110,000 USD");
                Job job2 = new Job(company.getId(), "Backend Engineer", "Design and implement our server-side logic.", "San Francisco, CA", "130,000 USD");
                jobDao.postJob(job1);
                jobDao.postJob(job2);
            }

            // 3. Create a sample applicant user
            User applicant = userDao.getUserByEmail("applicant@example.com");
            if (applicant == null) {
                applicant = new User("Demo Applicant", "applicant@example.com", "admin123@", "Applicant");
                userDao.registerUser(applicant);
            }

            // 4. Create an admin user
            User admin = userDao.getUserByEmail("admin@admin.com");
            if (admin == null) {
                admin = new User("Admin User", "admin@admin.com", "admin123@", "Admin");
                userDao.registerUser(admin);
            }

            response.getWriter().println("Database seeded successfully! Sample users (applicant, company, admin) and jobs created.");

        } catch (SQLException e) {
            throw new ServletException("Database error during seeding", e);
        }
    }
}
