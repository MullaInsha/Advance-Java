<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>JSP</h1>
<!-- declaration tag- -->
<%!
int a=10;
		public String demo(){
			return "I am demo method";
        }
%>
<br>
<!-- Expression -->
<%= a %>
<%= demo() %>
<!-- Scriptlet -->
<%
int b=20;
String name="insha";

%>
<br>
<%=b %>
<%=name %>
</body>
</html>