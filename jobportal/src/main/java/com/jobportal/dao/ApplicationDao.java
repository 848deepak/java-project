package com.jobportal.dao;

import com.jobportal.model.Application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDao {

    public void applyForJob(Application application) throws SQLException {
        String sql = "INSERT INTO applications (job_id, applicant_id, cover_letter, experience, skills, resume_url) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, application.getJobId());
            stmt.setInt(2, application.getApplicantId());
            stmt.setString(3, application.getCoverLetter());
            stmt.setInt(4, application.getExperience());
            stmt.setString(5, application.getSkills());
            stmt.setString(6, application.getResumeUrl());
            stmt.executeUpdate();
        }
    }

    public List<Application> getAllApplications() throws SQLException {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT * FROM applications";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Application app = new Application();
                app.setId(rs.getInt("id"));
                app.setJobId(rs.getInt("job_id"));
                app.setApplicantId(rs.getInt("applicant_id"));
                app.setStatus(rs.getString("status"));
                applications.add(app);
            }
        }
        return applications;
    }

    public void updateApplicationStatus(int applicationId, String status) throws SQLException {
        String sql = "UPDATE applications SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, applicationId);
            stmt.executeUpdate();
        }
    }

    public List<Application> getApplicationsByJob(int jobId) throws SQLException {
        List<Application> applications = new ArrayList<>();
        String sql = "SELECT a.id, a.job_id, a.applicant_id, a.status, a.cover_letter, a.experience, a.skills, a.resume_url, u.full_name " +
                     "FROM applications a " +
                     "JOIN users u ON a.applicant_id = u.id " +
                     "WHERE a.job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, jobId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Application app = new Application();
                    app.setId(rs.getInt("id"));
                    app.setJobId(rs.getInt("job_id"));
                    app.setApplicantId(rs.getInt("applicant_id"));
                    app.setStatus(rs.getString("status"));
                    app.setCoverLetter(rs.getString("cover_letter"));
                    app.setExperience(rs.getInt("experience"));
                    app.setSkills(rs.getString("skills"));
                    app.setResumeUrl(rs.getString("resume_url"));
                    app.setApplicantName(rs.getString("full_name"));
                    applications.add(app);
                }
            }
        }
        return applications;
    }

    public List<Integer> getAppliedJobIds(int applicantId) throws SQLException {
        List<Integer> appliedJobIds = new ArrayList<>();
        String sql = "SELECT job_id FROM applications WHERE applicant_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, applicantId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    appliedJobIds.add(rs.getInt("job_id"));
                }
            }
        }
        return appliedJobIds;
    }
}
