<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Usuario"%>

<%
    HttpSession sesion = request.getSession(false);
    Usuario usuario = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;

    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Crear tema</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilos.css">
</head>
<body>

<div class="nav">
  <div class="nav-left">
    <div class="logo">ForoWebJava</div>
    <div class="tag">MVC · JSP · MySQL</div>
  </div>
  <div class="nav-right">
    <a class="nav-link" href="<%= request.getContextPath() %>/perfil.jsp">Perfil</a>
    <a class="nav-link" href="<%= request.getContextPath() %>/foro">Foro</a>
    <a class="nav-link danger" href="<%= request.getContextPath() %>/logout">Cerrar sesión</a>
  </div>
</div>

<div class="page">
  <div class="card" style="width: 760px;">

    <div style="display:flex; justify-content:space-between; align-items:flex-start; gap:12px; flex-wrap:wrap;">
      <div>
        <h1 style="margin:0;">Crear nuevo tema</h1>
        <p class="subtitle" style="margin:6px 0 0 0;">
          Autor: <b><%= usuario.getNombre() %></b>
        </p>
      </div>
      <div style="display:flex; gap:10px;">
        <a class="btn-link" href="<%= request.getContextPath() %>/foro">← Volver</a>
      </div>
    </div>

    <hr style="border:0; height:1px; background: rgba(255,255,255,.12); margin:16px 0;">

    <% if (error != null) { %>
      <div class="alert"><%= error %></div>
    <% } %>

    <form action="<%= request.getContextPath() %>/crear-tema" method="post">
      <label>Título</label>
      <input type="text" name="titulo" maxlength="120" required
             style="width:100%; margin-top:6px; padding:10px; border-radius:10px; border:none; outline:none; background:#eef2ff;">

      <label style="margin-top:12px; display:block;">Descripción</label>
      <textarea name="descripcion" rows="4" maxlength="500" required
        style="width:100%; margin-top:6px; padding:10px; border-radius:10px; border:none; outline:none; background:#eef2ff; resize: vertical;"></textarea>

      <button type="submit" style="margin-top:12px;">Crear</button>
    </form>

  </div>
</div>

</body>
</html>
