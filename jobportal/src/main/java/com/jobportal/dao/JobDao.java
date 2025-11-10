package com.jobportal.dao;

import com.jobportal.model.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDao {

    public void postJob(Job job) throws SQLException {
        String sql = "INSERT INTO jobs (company_id, title, description, location, salary) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, job.getCompanyId());
            stmt.setString(2, job.getTitle());
            stmt.setString(3, job.getDescription());
            stmt.setString(4, job.getLocation());
            stmt.setString(5, job.getSalary());
            stmt.executeUpdate();
        }
    }

    public List<Job> getJobsByCompany(int companyId) throws SQLException {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs WHERE company_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, companyId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setCompanyId(rs.getInt("company_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getString("salary"));
                job.setDatePosted(rs.getTimestamp("date_posted"));
                jobs.add(job);
            }
        }
        return jobs;
    }

    public List<Job> getAllJobs() throws SQLException {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs ORDER BY date_posted DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setCompanyId(rs.getInt("company_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getString("salary"));
                job.setDatePosted(rs.getTimestamp("date_posted"));
                jobs.add(job);
            }
        }
        return jobs;
    }
    
    public List<Job> searchJobs(String title, String location) throws SQLException {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT * FROM jobs WHERE title LIKE ? AND location LIKE ? ORDER BY date_posted DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + title + "%");
            stmt.setString(2, "%" + location + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setCompanyId(rs.getInt("company_id"));
                job.setTitle(rs.getString("title"));
                job.setDescription(rs.getString("description"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getString("salary"));
                job.setDatePosted(rs.getTimestamp("date_posted"));
                jobs.add(job);
            }
        }
        return jobs;
    }
}
