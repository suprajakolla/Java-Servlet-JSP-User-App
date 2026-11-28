
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Application Status</title>
    <link rel="stylesheet" href="Msg.css">
</head>

<body>

<%
String msg = (String)request.getAttribute("msg");
String type = (String)request.getAttribute("type");

String heading = "Application Status";
String icon = "&#8505;";

if (msg != null && msg.toLowerCase().contains("invalid")) {
    heading = "Login Failed!";
    icon = "&#10006;";
}
else if (msg != null && msg.toLowerCase().contains("expired")) {
    heading = "Session Expired!";
    icon = "&#9888;";
}
else if (msg != null && msg.toLowerCase().contains("logout")) {
    heading = "Logged Out Successfully!";
    icon = "&#10004;";
}
%>

<div class="message-container">

    <div class="status-icon"><%= icon %></div>

    <h1><%= heading %></h1>

    <div class="message-box">
        <%= msg != null ? msg : "No message available." %>
    </div>

    <p class="thank-you">
        Thank you for using our application.
    </p>

    <a href="login.html" class="login-btn">
        Back to Login
    </a>

</div>

</body>
</html>
