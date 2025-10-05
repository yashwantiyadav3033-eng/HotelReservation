<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>New Reservation</h2>
	<form action="reservation" method="post">
	<input type="hidden" name="action" value="new">
	Guest name: <input type="text" name="guestName" ><br>
	Room Number:<input type="number" name="roomNumber"><br>
	Contact Number:<input type="text" name="contactNumber"><br>
	
	<input type="Submit" value="save">
	</form>

</body>
</html>