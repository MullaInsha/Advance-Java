<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h1>Welcome to Application</h1>
	<%
	String user = request.getParameter("user");
	String pass = request.getParameter("pwd");

	if (user.equals("admin") && pass.equals("root")) {
	%>
	<h2>
		Hello<%=user%></h2>

	<%
	} else {
	%>
	<h2>Invalid username or password</h2>
	<%
	}
	%>
</body>
</html>