<%@ page import="com.jobportal.model.User" %>
<%@ page import="com.jobportal.dao.JobDao" %>
<%@ page import="com.jobportal.model.Job" %>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.dao.ApplicationDao" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"Applicant".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    JobDao jobDao = new JobDao();
    ApplicationDao applicationDao = new ApplicationDao();
    List<Job> jobs = jobDao.getAllJobs();
    List<Integer> appliedJobIds = applicationDao.getAppliedJobIds(user.getId());
%>
<html>
<head>
    <title>Applicant Dashboard</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</head>
<body>
<div class="container">
    <h2>Welcome, <%= user.getFullName() %>!</h2>
    <a href="logout" class="btn btn-danger">Logout</a>
    <hr>
    <%
        String successMessage = (String) session.getAttribute("successMessage");
        if (successMessage != null) {
    %>
    <div class="alert alert-success" role="alert">
        <%= successMessage %>
    </div>
    <%
        session.removeAttribute("successMessage");
        }
    %>
    <h3>Available Jobs</h3>
    <form action="applicant_dashboard.jsp" method="get">
        <div class="form-row">
            <div class="col">
                <input type="text" class="form-control" name="title" placeholder="Job Title">
            </div>
            <div class="col">
                <input type="text" class="form-control" name="location" placeholder="Location">
            </div>
            <div class="col">
                <button type="submit" class="btn btn-primary">Search</button>
            </div>
        </div>
    </form>
    <hr>
    <%
        String searchTitle = request.getParameter("title");
        String searchLocation = request.getParameter("location");
        if (searchTitle != null || searchLocation != null) {
            jobs = jobDao.searchJobs(searchTitle == null ? "" : searchTitle, searchLocation == null ? "" : searchLocation);
        }
    %>
    <div class="list-group">
        <% for (Job job : jobs) { %>
        <div class="list-group-item">
            <h5 class="mb-1"><%= job.getTitle() %></h5>
            <p class="mb-1"><%= job.getDescription() %></p>
            <small>Location: <%= job.getLocation() %> | Salary: <%= job.getSalary() %></small>
            <% if (appliedJobIds.contains(job.getId())) { %>
                <button type="button" class="btn btn-secondary btn-sm float-right" disabled>Applied</button>
            <% } else { %>
                <button type="button" class="btn btn-success btn-sm float-right" data-toggle="modal" data-target="#applyModal-<%= job.getId() %>">Apply</button>
            <% } %>
        </div>

        <!-- Modal -->
        <div class="modal fade" id="applyModal-<%= job.getId() %>" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="exampleModalLabel">Apply for <%= job.getTitle() %></h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <form action="apply_job" method="post">
                        <div class="modal-body">
                            <input type="hidden" name="jobId" value="<%= job.getId() %>">
                            <div class="form-group">
                                <label>Name</label>
                                <input type="text" class="form-control" value="<%= user.getFullName() %>" readonly>
                            </div>
                            <div class="form-group">
                                <label>Email</label>
                                <input type="email" class="form-control" value="<%= user.getEmail() %>" readonly>
                            </div>
                            <div class="form-group">
                                <label for="experience">Years of Experience</label>
                                <input type="number" class="form-control" id="experience" name="experience" required>
                            </div>
                            <div class="form-group">
                                <label for="skills">Skills (comma-separated)</label>
                                <input type="text" class="form-control" id="skills" name="skills" required>
                            </div>
                            <div class="form-group">
                                <label for="resumeUrl">Resume URL</label>
                                <input type="url" class="form-control" id="resumeUrl" name="resumeUrl" required>
                            </div>
                            <div class="form-group">
                                <label for="coverLetter">Cover Letter</label>
                                <textarea class="form-control" id="coverLetter" name="coverLetter" rows="5" required></textarea>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
                            <button type="submit" class="btn btn-primary">Submit Application</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        <% } %>
    </div>
</div>
</body>
</html>
