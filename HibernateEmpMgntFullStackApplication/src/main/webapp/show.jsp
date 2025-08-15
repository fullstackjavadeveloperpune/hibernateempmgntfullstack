<%@page import="java.util.Date"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
<title>Employee List</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background-color: #f8f9fa;
    }
    .navbar {
        box-shadow: 0px 2px 6px rgba(0,0,0,0.1);
    }
    .table th {
        position: sticky;
        top: 0;
        background-color: #343a40;
        color: white;
        z-index: 1;
    }
    .table-hover tbody tr:hover {
        background-color: #e9f7ef;
    }
    .btn-sm {
        padding: 4px 8px;
        font-size: 0.85rem;
    }
</style>
</head>
<body>

<header>
    <nav class="navbar navbar-expand-md navbar-dark bg-success">
        <div class="container">
            <a href="http://www.fullstackjavadeveloper.in" class="navbar-brand fw-bold">Employee Mgmt App</a>
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a href="<%=request.getContextPath()%>/list" class="nav-link active">Employees</a>
                </li>
            </ul>
        </div>
    </nav>
</header>

<div class="container mt-5">
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0">List of Employees</h4>
            <a href="signup.jsp" class="btn btn-light btn-sm">➕ Add Employee</a>
        </div>
        <div class="card-body p-0">
            <div class="table-responsive">
                <table class="table table-bordered table-hover mb-0">
                    <thead>
                        <tr>
                            <th><a href="EmployeeController?action=sortbyid" class="text-white">Id</a></th>
                            <th><a href="EmployeeController?action=sortbyname" class="text-white">Name</a></th>
                            <th>Address</th>
                            <th><a href="EmployeeController?action=sortbysalary" class="text-white">Salary</a></th>
                            <th>Contact</th>
                            <th><a href="EmployeeController?action=sortbydept" class="text-white">Department</a></th>
                            <th><a href="EmployeeController?action=sortbygender" class="text-white">Gender</a></th>
                            <th><a href="EmployeeController?action=sortbydob" class="text-white">DOB</a></th>
                            <th>Email</th>
                            <th>Password</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="employee" items="${empList}">
                            <tr>
                                <td>${employee.empId}</td>
                                <td>${employee.empName}</td>
                                <td>${employee.empAddress}</td>
                                <td>${employee.empSalary}</td>
                                <td>${employee.empContactNumber}</td>
                                <td>${employee.empDepartment}</td>
                                <td>${employee.empGender}</td>
                                <td><fmt:formatDate value="${employee.empDOB}" type="date" pattern="dd-MM-yyyy" /></td>
                                <td>${employee.empEmailId}</td>
                                <td>${employee.empPassword}</td>
                                <td>
                                    <a href="EmployeeController?action=edit_form&empid=${employee.empId}" class="btn btn-warning btn-sm">✏️</a>
                                    <a href="EmployeeController?action=deletebyid&empid=${employee.empId}" class="btn btn-danger btn-sm">🗑️</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
        <div class="card-footer text-end">
            <a href="EmployeeController?action=deleteall" class="btn btn-danger btn-sm">🗑️ Delete All</a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
