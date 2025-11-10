<%@ page import="com.jobportal.model.User" %>
<%@ page import="com.jobportal.dao.JobDao" %>
<%@ page import="com.jobportal.model.Job" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"Company".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    JobDao jobDao = new JobDao();
    List<Job> jobs = jobDao.getJobsByCompany(user.getId());
%>
<html>
<head>
    <title>Company Dashboard</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container">
    <h2>Welcome, <%= user.getFullName() %>!</h2>
    <a href="logout" class="btn btn-danger">Logout</a>
    <hr>
    <h3>Post a New Job</h3>
    <form action="post_job" method="post">
        <div class="form-group">
            <label for="title">Title</label>
            <input type="text" class="form-control" id="title" name="title" required>
        </div>
        <div class="form-group">
            <label for="description">Description</label>
            <textarea class="form-control" id="description" name="description" required></textarea>
        </div>
        <div class="form-group">
            <label for="location">Location</label>
            <input type="text" class="form-control" id="location" name="location" required>
        </div>
        <div class="form-group">
            <label for="salary">Salary</label>
            <input type="text" class="form-control" id="salary" name="salary">
        </div>
        <button type="submit" class="btn btn-primary">Post Job</button>
    </form>
    <hr>
    <h3>Your Posted Jobs</h3>
    <table class="table">
        <thead>
        <tr>
            <th>Title</th>
            <th>Description</th>
            <th>Location</th>
            <th>Salary</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <% for (Job job : jobs) { %>
        <tr>
            <td><%= job.getTitle() %></td>
            <td><%= job.getDescription() %></td>
            <td><%= job.getLocation() %></td>
            <td><%= job.getSalary() %></td>
            <td>
                <a href="view_applicants.jsp?jobId=<%= job.getId() %>" class="btn btn-info btn-sm">View Applicants</a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>
