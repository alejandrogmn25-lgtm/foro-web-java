<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Usuario"%>

<%
    Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuario") : null;

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mi Perfil</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilos.css">
</head>
<body>

<!-- NAVBAR -->
<div class="nav">
    <div class="nav-left">
        <div class="logo">ForoWebJava</div>
        <div class="tag">MVC · JSP · MySQL</div>
    </div>

    <div class="nav-right">
        <a class="nav-link active" href="<%= request.getContextPath() %>/perfil.jsp">Perfil</a>
        <a class="nav-link" href="<%= request.getContextPath() %>/foro">Foro</a>
        <a class="nav-link danger" href="<%= request.getContextPath() %>/logout">Cerrar sesión</a>
    </div>
</div>

<!-- CONTENIDO -->
<div class="page">
    <div class="card gradient-border">

        <div class="card-head">
            <div>
                <h1 class="title">Mi Perfil</h1>
                <p class="subtitle">Sesión activa</p>
            </div>

            <div class="badge">
                <span class="dot"></span> Online
            </div>
        </div>

        <div class="divider"></div>

        <!-- INFO EN CUADROS -->
        <div class="grid-2">
            <div class="tile">
                <div class="tile-label">Nombre</div>
                <div class="tile-value"><%= usuario.getNombre() %></div>
            </div>

            <div class="tile">
                <div class="tile-label">Correo</div>
                <div class="tile-value"><%= usuario.getCorreo() %></div>
            </div>
        </div>

        <!-- ACCIONES -->
        <div class="actions">
            <a class="btn primary" href="<%= request.getContextPath() %>/foro">Ir al foro</a>
            <a class="btn ghost" href="<%= request.getContextPath() %>/logout">Cerrar sesión</a>
        </div>

    </div>
</div>

</body>
</html>
