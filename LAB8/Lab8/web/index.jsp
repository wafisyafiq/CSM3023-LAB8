<%-- 
    Document   : index
    Created on : 2 Jun 2026, 7:55:34 pm
    Author     : wafi
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>User Management Application</title>

<link rel="stylesheet"
href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">

</head>

<body>

<h1>
Application MVC System for Employee Management
</h1>

<br>

<ul>

<li>
<a href="<%=request.getContextPath()%>/list">
All Employee List
</a>
</li>

<li>
<a href="<%=request.getContextPath()%>/new">
Add New Employee
</a>
</li>

<li>
<a href="<%=request.getContextPath()%>/list">
Edit Employee
</a>
</li>

</ul>

</body>
</html>
