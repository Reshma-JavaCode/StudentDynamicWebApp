<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,java.util.ArrayList,com.vcube.model.StudentModel,com.vcube.dao.StudentDAO" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Insert title here</title>
<!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
<%@ include file="navbar.jsp" %>
<%-- <h1>Welcome <%= request.getAttribute("username") %></h1> --%> 
 <h1>Welcome <%= session.getAttribute("username") %></h1>
 
<a href="./contact.jsp">contact us</a>

<% List<StudentModel> l=new ArrayList<>(); 
	StudentDAO sd=new StudentDAO();
	l=sd.getAllStudents();
%>
<table class="table table-striped table-hover">

    <tr>
        <th>User Name</th>
        <th>First Name</th>
        <th>Last Name</th>
        <th colspan="2">Action</th>
    </tr>

    <% for(StudentModel i : l) { %>

    <tr>
        <td><%= i.getUsername() %></td>
        <td><%= i.getFirstname() %></td>
        <td><%= i.getLastname() %></td>
        <td><a href="EditController?username=<%= i.getUsername() %>">Edit</a></td>
        <td><a href="#"  data-bs-toggle="modal" data-bs-target="#deleteModal<%= i.getUsername() %>">Delete</a></td>
    </tr>

 
<div class="modal fade" id="deleteModal<%= i.getUsername() %>" >
<div class="modal-dialog">
<div class="modal-content">

<div class="modal-header">
<h5 class="modal-title">Confirm Delete</h5>
<button type="button" class="btn-close" data-bs-dismiss="modal"></button>
</div>

<div class="modal-body">
 Are you sure you want to delete this student?<b><%= i.getUsername() %></b>?
</div>

<div class="modal-footer">
<button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
<a href="DeleteController?username=<%= i.getUsername() %>" id="confirmDelete" class="btn btn-danger">Delete </a>
</div>

</div>
</div>
</div>


<% } %>
</table>

<%@ include file="footer.jsp" %>

<!-- Bootstrap 5 JavaScript -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>
</body>
</html>