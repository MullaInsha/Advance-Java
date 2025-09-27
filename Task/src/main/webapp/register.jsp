<%@page import="java.io.PrintWriter"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Register</title>
</head>
<body>
<% 
    String errorMessage = request.getParameter("error");
    if (errorMessage != null) {
%>
        <p style="color:red;"><%= errorMessage %></p>
<% 
    }
%>

<form action="first">
    <h1>Register</h1>
    Name: <input type="text" name="name" required><br>
    Email: <input type="email" id="email" name="email" required><br>
    Phone: <input type="number" name="phone" required><br>
    Password: <input type="password" name="password" required><br>
    <button type="submit">Register</button>
</form>
</body>
</html>
