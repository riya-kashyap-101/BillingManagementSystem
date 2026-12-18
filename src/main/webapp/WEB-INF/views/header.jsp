<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Billing Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <span class="brand">Billing System</span>
    <div class="links">
        <a href="${pageContext.request.contextPath}/dashboard" class="${param.active == 'dashboard' ? 'active' : ''}">Dashboard</a>
        <a href="${pageContext.request.contextPath}/products" class="${param.active == 'products' ? 'active' : ''}">Products</a>
        <a href="${pageContext.request.contextPath}/customers" class="${param.active == 'customers' ? 'active' : ''}">Customers</a>
        <a href="${pageContext.request.contextPath}/billing" class="${param.active == 'billing' ? 'active' : ''}">New Bill</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</nav>
<div class="container">
