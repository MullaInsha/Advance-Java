<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"
import="java.sql.*"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>User Details</title>
</head>
<body>


<%
    // Retrieve the current session without creating a new one
    HttpSession se = request.getSession(false);
    
    // Assume the session and attributes are valid
    if (se  != null) {
        String email = (String) session.getAttribute("Email");
        String phone = (String) session.getAttribute("Phone");
%>
        <h1>Details</h1>
        <h2>Email: <%= email %></h2>
        <h2>Phone: <%= phone %></h2>
<%
    }
%>

</body>
</html>
