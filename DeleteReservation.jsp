<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Delete Reservation</h2>
	<form action="reservation" method="post">
		<input type="hidden" name="action" value="delete">
		Reservation id:<input type="number" name="resId"><br>
		<input type="submit" value="Delete">
	</form>
</body>
</html>