<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Room details</h2>
	<%
		Integer room=(Integer)request.getAttribute("roomNumber");//getAttribute returns string
	%>
	<p><b>Room Number:</b> <%= room %></p>
	<a href="index.jsp">Go Back</a>
</body>
</html>