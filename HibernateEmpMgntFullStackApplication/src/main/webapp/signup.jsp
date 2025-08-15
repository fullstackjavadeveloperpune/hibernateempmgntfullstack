<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignUp</title>
</head>
<body style="background-color: pink">
<form action="EmployeeController" method="get">

<input type="hidden" name="action" value="signup" style="text-align: center;">

Name<input type="text" name="empName"><br>
Address<input type="text" name="empAddress"><br>
Salary<input type="text" name="empSalary"><br>
Contact Number<input type="text" name="empContactNumber"><br>
Department<br>
HR<input type="checkbox" name="empDepartment" value="HR">
R&D<input type="checkbox" name="empDepartment" value="R&D">
FIN<input type="checkbox" name="empDepartment" value="FIN"><br>

Gender<br>
Male<input type="radio" name="empGender" value="Male">
Female<input type="radio" name="empGender" value="Female"><br>

DOB<input type="date" name="empDOB"><br>
Email<input type="email" name="empEmailId"><br>
Password<input type="password" name="empPassword"><br>

<input type="submit" value="SignUp">
</form>
</body>
</html>