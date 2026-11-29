
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="userApp.*"%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>My Profile</title>

    <link rel="stylesheet" href="viewprofile.css">

</head>

<body>

<%
UserBean ub = (UserBean)session.getAttribute("ubean");

if (ub == null) {
    response.sendRedirect("login.html");
    return;
}

String fname = ub.getFname();
%>

<div class="profile-container">

    <div class="profile-header">

        <div class="profile-icon">&#128100;</div>

        <h1>My Profile</h1>

        <p>Welcome, <%= fname %>!</p>

    </div>

    <div class="profile-details">

        <h2>Personal Information</h2>

        <div class="detail-row">
            <span>First Name</span>
            <strong><%= ub.getFname() %></strong>
        </div>

        <div class="detail-row">
            <span>Last Name</span>
            <strong><%= ub.getLname() %></strong>
        </div>

        <div class="detail-row">
            <span>Address</span>
            <strong><%= ub.getAddr() %></strong>
        </div>

        <div class="detail-row">
            <span>Email Address</span>
            <strong><%= ub.getMid() %></strong>
        </div>

        <div class="detail-row">
            <span>Phone Number</span>
            <strong><%= ub.getPhno() %></strong>
        </div>

    </div>

    <div class="profile-actions">

        <a href="edit" class="edit-btn">Edit Profile</a>

        <a href="logout" class="logout-btn">Logout</a>

    </div>

</div>

</body>
</html>
