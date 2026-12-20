
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Integer totalStudents =
        (Integer) request.getAttribute("totalStudents");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f1f5f9;
}

header {
    background: #1e293b;
    color: white;
    padding: 20px 35px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

header a {
    color: white;
    text-decoration: none;
    background: #dc2626;
    padding: 10px 15px;
    border-radius: 6px;
}

.container {
    padding: 35px;
}

.card {
    background: white;
    padding: 25px;
    border-radius: 10px;
    max-width: 350px;
    box-shadow: 0 3px 15px rgba(0,0,0,0.06);
}

.card h3 {
    color: #64748b;
}

.number {
    font-size: 35px;
    font-weight: bold;
    color: #2563eb;
}

.actions {
    margin-top: 30px;
}

.actions a {
    display: inline-block;
    margin: 8px 8px 8px 0;
    padding: 13px 20px;
    background: #2563eb;
    color: white;
    text-decoration: none;
    border-radius: 7px;
}

.actions a:hover {
    background: #1d4ed8;
}
</style>
</head>

<body>

<header>
    <h2>Espace Administrateur</h2>
    <a href="<%= request.getContextPath() %>/logout">Déconnexion</a>
</header>

<div class="container">

    <h2>Bienvenue, <%= user.getUsername() %></h2>

    <div class="card">
        <h3>Nombre total des étudiants</h3>
        <div class="number">
            <%= totalStudents == null ? 0 : totalStudents %>
        </div>
    </div>

    <div class="actions">
        <a href="<%= request.getContextPath() %>/students">
            Gestion des étudiants
        </a>
    </div>
    <a href="<%= request.getContextPath() %>/matieres">
    Gestion des matières
</a>

</div>

</body>
</html>
