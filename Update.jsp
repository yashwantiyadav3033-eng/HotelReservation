<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Reservation</title>
</head>
<body>
    <h2>Update Reservation</h2>
    <form action="reservation" method="post">
        <input type="hidden" name="action" value="fetch">
        Reservation Id: <input type="number" name="resId" required><br><br>
        <input type="submit" value="Next">
    </form>
</body>
</html>
