<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,java.util.ArrayList,com.vcube.model.StudentModel,com.vcube.dao.StudentDAO" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>edit page</title>
<!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body>
<%@ include file="navbar.jsp" %>
<%-- <h1>Welcome <%= request.getAttribute("username") %></h1> --%> 
<h2>Edit Page</h2>
 

<h1>Welcome <%= session.getAttribute("username") %></h1>

<a href="./contact.jsp">Contact Us</a>

<p><%= request.getParameter("username") %></p>

<%
StudentModel sm= (StudentModel)request.getAttribute("student");
%>
<form action="EditController" method="post" class="form-group">
<label>User Name:</label>
<input type="text"  name="username" value="<%= request.getParameter("username") %>" class="form-control" readonly>
<Label>First Name:</Label>
<input type="text" class="form-control" name="firstname" value="<%= sm.getFirstname() %>">
<label>Last Name:</label>
<input type="text" class="form-control" name="lastname" value="<%= sm.getLastname() %>">


<button  type="submit">UPDATE</button>
</form>

<%@ include file="footer.jsp" %>
<!-- Bootstrap 5 JavaScript -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>
</body>
</html>