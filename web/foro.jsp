<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Usuario"%>
<%@page import="modelo.Tema"%>

<%
    HttpSession sesion = request.getSession(false);
    Usuario usuario = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Tema> temas = (List<Tema>) request.getAttribute("temas");
    if (temas == null) temas = java.util.Collections.emptyList();

    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Foro - Temas</title>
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
  <div class="card" style="width: 980px;">

    <div style="display:flex; justify-content:space-between; align-items:center; gap:12px; flex-wrap:wrap;">
      <div>
        <h1 style="margin:0;">Temas</h1>
        <p class="subtitle" style="margin:6px 0 0 0;">
          Bienvenido: <b><%= usuario.getNombre() %></b>
        </p>
      </div>

      <div style="display:flex; gap:10px;">
        <a class="btn-link" href="<%= request.getContextPath() %>/crear_tema.jsp">+ Crear tema</a>
      </div>
    </div>

    <hr style="border:0; height:1px; background: rgba(255,255,255,.12); margin:16px 0;">

    <% if (error != null) { %>
      <div class="alert"><%= error %></div>
    <% } %>

    <!-- GRID de cards -->
    <div style="display:grid; grid-template-columns:repeat(auto-fit, minmax(260px, 1fr)); gap:14px; margin-top:12px;">
      <% if (temas.isEmpty()) { %>
        <div style="opacity:.75; padding:14px; border-radius:12px; border:1px dashed rgba(255,255,255,.18);">
          Aún no hay temas. Crea el primero ✨
        </div>
      <% } else { %>

        <% for (Tema t : temas) { %>
          <a href="<%= request.getContextPath() %>/tema?id=<%= t.getId() %>"
             style="text-decoration:none; color:inherit;">
            <div style="background: rgba(15,23,42,.55); border: 1px solid rgba(255,255,255,.08);
                        border-radius:12px; padding:14px 14px;">
              <div style="font-weight:800; font-size:16px;"><%= t.getTitulo() %></div>

              <div style="margin-top:8px; opacity:.9; font-size:13px; line-height:1.35; min-height:42px;">
                <%= t.getDescripcion() %>
              </div>

              <div style="display:flex; justify-content:space-between; gap:10px; margin-top:12px; flex-wrap:wrap;">
                <span style="opacity:.85; font-size:12px;">👤 <%= t.getAutor() %></span>
                <span style="opacity:.85; font-size:12px;">💬 <%= t.getTotalMensajes() %> mensajes</span>
              </div>
            </div>
          </a>
        <% } %>

      <% } %>
    </div>

  </div>
</div>

</body>
</html>

