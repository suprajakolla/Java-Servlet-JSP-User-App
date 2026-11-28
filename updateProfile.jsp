<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="userApp.*"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Profile Status</title>
    <link rel="stylesheet" href="updateprofile.css">
</head>
<body>

<%
String fname = (String)request.getAttribute("fname");
String msg = (String)request.getAttribute("msg");
%>

<div class="status-container">

    <div class="success-icon">&#10004;</div>

    <h1>Profile Update Status</h1>

    <p class="welcome">
        Page belongs to <strong><%= fname %></strong>
    </p>

    <div class="message-box">
        <%= msg %>
    </div>

    <div class="action-buttons">

        <a href="view" class="view-btn">
            View Profile
        </a>

        <a href="logout" class="logout-btn">
            Logout
        </a>

    </div>

</div>

</body>
</html>
