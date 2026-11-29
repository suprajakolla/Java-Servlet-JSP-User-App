
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="userApp.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>User Dashboard</title>

<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: Arial, Helvetica, sans-serif;
    }

    body {
        background: #f1f5f9;
        min-height: 100vh;
    }

    .navbar {
        background: #172554;
        color: white;
        padding: 20px 50px;
        display: flex;
        justify-content: space-between;
        align-items: center;
    }

    .navbar h2 {
        font-size: 24px;
    }

    .navbar span {
        color: #bfdbfe;
        font-size: 14px;
    }

    .container {
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 85vh;
        padding: 30px;
    }

    .dashboard {
        background: white;
        width: 420px;
        max-width: 100%;
        padding: 40px;
        border-radius: 18px;
        box-shadow: 0 10px 30px rgba(0,0,0,0.08);
        text-align: center;
    }

    .avatar {
        width: 85px;
        height: 85px;
        border-radius: 50%;
        background: #dbeafe;
        color: #1d4ed8;
        display: flex;
        justify-content: center;
        align-items: center;
        font-size: 35px;
        font-weight: bold;
        margin: 0 auto 20px;
    }

    .dashboard h1 {
        font-size: 26px;
        color: #1e293b;
        margin-bottom: 10px;
    }

    .dashboard p {
        color: #64748b;
        margin-bottom: 30px;
        font-size: 15px;
    }

    .menu {
        display: flex;
        flex-direction: column;
        gap: 15px;
    }

    .menu a {
        display: block;
        text-decoration: none;
        padding: 16px;
        border-radius: 10px;
        font-size: 16px;
        font-weight: bold;
        transition: 0.3s;
    }

    .view {
        background: #eff6ff;
        color: #2563eb;
        border: 1px solid #bfdbfe;
    }

    .view:hover {
        background: #2563eb;
        color: white;
    }

    .edit {
        background: #f0fdf4;
        color: #16a34a;
        border: 1px solid #bbf7d0;
    }

    .edit:hover {
        background: #16a34a;
        color: white;
    }

    .logout {
        background: #fef2f2;
        color: #dc2626;
        border: 1px solid #fecaca;
    }

    .logout:hover {
        background: #dc2626;
        color: white;
    }

    .footer {
        margin-top: 25px;
        font-size: 13px;
        color: #94a3b8;
    }

    @media (max-width: 480px) {
        .navbar {
            padding: 18px 20px;
        }

        .dashboard {
            padding: 30px 22px;
        }
    }
</style>
</head>

<body>

<%
    UserBean ub = (UserBean)session.getAttribute("ubean");

    if (ub == null) {
        response.sendRedirect("login.html");
        return;
    }
%>

<div class="navbar">
    <h2>UserApp</h2>
    <span>Dashboard</span>
</div>

<div class="container">

    <div class="dashboard">

        <div class="avatar">U</div>

        <h1>Welcome, <%= ub.getFname() %>!</h1>

        <p>Manage your account from your dashboard.</p>

        <div class="menu">

            <a href="view" class="view">
                &#128100; View Profile
            </a>

            <a href="edit" class="edit">
                &#9998; Edit Profile
            </a>

            <a href="Logout" class="logout">
                &#10162; Log Out
            </a>

        </div>

        <div class="footer">
            UserApp &copy; 2026 | Your Personal Dashboard
        </div>

    </div>

</div>

</body>
</html>
