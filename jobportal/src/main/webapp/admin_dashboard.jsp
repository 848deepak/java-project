<%@ page import="com.jobportal.model.User" %>
<%@ page import="com.jobportal.dao.JobDao" %>
<%@ page import="com.jobportal.model.Job" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.dao.ApplicationDao" %>
<%@ page import="com.jobportal.model.Application" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"Admin".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    ApplicationDao applicationDao = new ApplicationDao();
    List<Application> applications = applicationDao.getAllApplications();
%>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container">
    <h2>Welcome, Admin!</h2>
    <a href="logout" class="btn btn-danger">Logout</a>
    <hr>
    <h3>All Applications</h3>
    <table class="table">
        <thead>
        <tr>
            <th>Job Title</th>
            <th>Applicant Name</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <% for (Application app : applications) { %>
        <tr>
            <td><%= app.getJobId() %></td>
            <td><%= app.getApplicantId() %></td>
            <td><%= app.getStatus() %></td>
            <td>
                <form action="update_status" method="post" style="display: inline;">
                    <input type="hidden" name="applicationId" value="<%= app.getId() %>">
                    <button type="submit" name="status" value="Accepted" class="btn btn-success btn-sm">Accept</button>
                    <button type="submit" name="status" value="Rejected" class="btn btn-danger btn-sm">Reject</button>
                </form>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
</div>
</body>
</html>
