<%-- 
    Document   : error
    Created on : 2 Jun 2026, 8:29:24 pm
    Author     : wafi
--%>

<%@ page contentType="text/html"
pageEncoding="UTF-8"
isErrorPage="true"%>

<!DOCTYPE html>

<html>

<head>
<title>Error</title>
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
