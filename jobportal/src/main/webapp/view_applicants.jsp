<%@ page import="com.jobportal.model.User" %>
<%@ page import="com.jobportal.dao.ApplicationDao" %>
<%@ page import="com.jobportal.model.Application" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"Company".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    int jobId = Integer.parseInt(request.getParameter("jobId"));
    ApplicationDao applicationDao = new ApplicationDao();
    List<Application> applications = applicationDao.getApplicationsByJob(jobId);
%>
<html>
<head>
    <title>View Applicants</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container">
    <h2>Applicants for Job #<%= jobId %></h2>
    <a href="company_dashboard.jsp" class="btn btn-secondary">Back to Dashboard</a>
    <hr>
    <table class="table">
        <thead>
        <tr>
            <th>Applicant Name</th>
            <th>Experience (Years)</th>
            <th>Skills</th>
            <th>Resume</th>
            <th>Cover Letter</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <% for (Application app : applications) { %>
        <tr>
            <td><%= app.getApplicantName() %></td>
            <td><%= app.getExperience() %></td>
            <td><%= app.getSkills() %></td>
            <td><a href="<%= app.getResumeUrl() %>" target="_blank">View Resume</a></td>
            <td><%= app.getCoverLetter() %></td>
            <td><%= app.getStatus() %></td>
            <td>
                <form action="update_status" method="post" style="display: inline;">
                    <input type="hidden" name="applicationId" value="<%= app.getId() %>">
                    <input type="hidden" name="jobId" value="<%= jobId %>">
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
