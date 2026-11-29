<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="userApp.*"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Profile</title>
    <link rel="stylesheet" href="editprofile.css">
</head>
<body>

<%
UserBean ub = (UserBean)session.getAttribute("ubean");

if (ub == null) {
    response.sendRedirect("login.html");
    return;
}
String fname = (String)request.getAttribute("fname");
%>

<div class="edit-container">

    <div class="edit-header">
        <div class="edit-icon">&#9998;</div>
        <h1>Edit Your Profile</h1>
        <p>Page belongs to <strong><%= fname %></strong></p>
    </div>

    <form action="update" method="post">

        <div class="form-group">
            <label>Address</label>
            <div class="input-box">
                <span class="field-icon">&#8962;</span>
                <input type="text" name="addr"
                    value="<%= ub.getAddr() %>" required>
            </div>
        </div>

        <div class="form-group">
            <label>Email Address</label>
            <div class="input-box">
                <span class="field-icon">&#9993;</span>
                <input type="email" name="mid"
                    value="<%= ub.getMid() %>" required>
            </div>
        </div>

        <div class="form-group">
            <label>Phone Number</label>
            <div class="input-box phone-box">
                <span class="country-code">+91</span>
                <input type="tel" name="phno"
                    value="<%= ub.getPhno() %>"
                    maxlength="10" pattern="[0-9]{10}"
                    inputmode="numeric" required>
            </div>
        </div>

        <button type="submit" class="update-btn">
            Update Profile
        </button>

        <a href="javascript:history.back()" class="back-link">
            &#8592; Back to Profile
        </a>

    </form>

</div>

</body>
</html>
