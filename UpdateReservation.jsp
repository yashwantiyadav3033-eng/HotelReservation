<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Update Reservation</h2>
	<form action="reservation" method="post" name="action" value="update">
	<input type="hidden" name="action" value="update">
	Reservation Id:<input type="number" name="resId"><br>
	Guest Name:<input type="text" name="guestName"><br>
	Room Number:<input type="number" name="roomNumber"><br>
	Contact Number:<input type="text" name="contactNumber"><br>
	Reservation Date:<input type="date" name="reservationDate"><br>
	<input type="submit" value="Update">
	
	</form>
</body>
</html>