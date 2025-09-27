<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Details are </h1><br>
<%
HttpSession hs =request.getSession(false);

if(hs==null){
	response.sendRedirect("login.jsp");
	
}else{
	
	
	String email= (String) hs.getAttribute("userEmail");
	  String phone = (String) hs.getAttribute("userPhone");
	 
	  %>

	  
       <h2>Email: <%= email %></h2><br>
       <h2>Phone: <%= phone %></h2>
<% 
	}


%>
</body>
</html>