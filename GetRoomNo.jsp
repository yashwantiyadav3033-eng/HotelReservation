<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Get Room Number</h2>
	<form action="reservation" method="post">
	<input type="hidden" name="action" value="getRoom">
	Enter Reservation Id:<input type="number" name="resId"><br>
	<input type="submit" value="GetRoomNo">
	</form>
</body>
</html>