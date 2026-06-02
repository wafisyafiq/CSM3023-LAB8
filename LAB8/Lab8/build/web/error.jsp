<%-- 
    Document   : error
    Created on : 2 Jun 2026, 7:55:51 pm
    Author     : wafi
--%>

<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"
isErrorPage="true" %>

<!DOCTYPE html>
<html>

<head>
<title>Error Page</title>
</head>

<body>

<center>

<h1>Error</h1>

<h2>
<%= exception.getMessage() %>
</h2>

</center>

</body>
</html>