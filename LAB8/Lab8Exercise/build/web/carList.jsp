<%-- 
    Document   : carList
    Created on : 2 Jun 2026, 8:28:42 pm
    Author     : wafi
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>

<title>Car Shop Management</title>

<link rel="stylesheet"
href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">

</head>

<body>

<header>

<nav class="navbar navbar-expand-md navbar-dark"
style="background-color: darkblue">

<div>
<a href="" class="navbar-brand">
Car Shop Management
</a>
</div>

<ul class="navbar-nav">
<li>
<a href="<%=request.getContextPath()%>/list"
class="nav-link">
Cars
</a>
</li>
</ul>

</nav>

</header>

<br>

<div class="container">

<h3 class="text-center">

Car Price List

</h3>

<hr>

<div class="container text-left">

<a href="<%=request.getContextPath()%>/new"
class="btn btn-success">

Add New Car

</a>

</div>

<br>

<table class="table table-bordered">

<thead>

<tr>

<th>ID</th>
<th>Brand</th>
<th>Model</th>
<th>Cyclinder</th>
<th>Price (RM)</th>
<th>Actions</th>

</tr>

</thead>

<tbody>

<c:forEach var="car"
items="${listCar}">

<tr>

<td>${car.car_id}</td>

<td>${car.brand}</td>

<td>${car.model}</td>

<td>${car.cyclinder}</td>

<td>${car.price}</td>

<td>

<a href="edit?id=${car.car_id}">
Edit
</a>

&nbsp;&nbsp;&nbsp;&nbsp;

<a href="delete?id=${car.car_id}">
Delete
</a>

</td>

</tr>

</c:forEach>

</tbody>

</table>

</div>

</body>
</html>
