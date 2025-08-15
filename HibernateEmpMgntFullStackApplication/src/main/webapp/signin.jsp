<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignIn</title>
</head>
<body style="background-color: lime;">

<%

if(request.getAttribute("msg")!=null){
	out.println(request.getAttribute("msg"));
}

%>

<form action="EmployeeController" method="get" style="text-align: center;">

<input type="hidden" name="action" value="signin">

Email<input type="email" name="empEmailId"><br>
Password<input type="password" name="empPassword"><br>

<input type="submit" value="SignIn">

</form>

</body>
</html>