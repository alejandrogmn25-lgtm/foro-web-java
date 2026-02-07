<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Mensaje"%>
<%@page import="modelo.Tema"%>
<%@page import="modelo.Usuario"%>
<%@page import="java.text.SimpleDateFormat"%>

<%
    HttpSession sesion = request.getSession(false);
    Usuario usuario = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;
    if (usuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Tema tema = (Tema) request.getAttribute("tema");
    if (tema == null) {
        response.sendRedirect(request.getContextPath() + "/foro");
        return;
    }

    List<Mensaje> mensajes = (List<Mensaje>) request.getAttribute("mensajes");
    if (mensajes == null) mensajes = java.util.Collections.emptyList();

    String error = (String) request.getAttribute("error");
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= tema.getTitulo() %></title>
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
        <h1 style="margin:0;"><%= tema.getTitulo() %></h1>
        <p class="subtitle" style="margin:6px 0 0 0;">
          <%= tema.getDescripcion() %>
        </p>
        <p style="margin:10px 0 0 0; opacity:.8; font-size:13px;">
          Autor: <b><%= tema.getAutor() %></b> · Tú: <b><%= usuario.getNombre() %></b>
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

    <form action="<%= request.getContextPath() %>/tema" method="post">
      <input type="hidden" name="idTema" value="<%= tema.getId() %>">

      <label>Escribe un mensaje</label>
      <textarea name="contenido" rows="3" maxlength="500"
        style="width:100%; margin-top:6px; padding:10px; border-radius:10px; border:none; outline:none; background:#eef2ff; resize: vertical;"
        placeholder="Máximo 500 caracteres..."></textarea>

      <button type="submit" style="margin-top:12px;">Publicar</button>
    </form>

    <h3 style="margin-top:22px;">Mensajes</h3>

    <div style="display:flex; flex-direction:column; gap:12px; margin-top:12px;">
      <% for (Mensaje m : mensajes) { %>
        <div style="background: rgba(15,23,42,.55); border: 1px solid rgba(255,255,255,.08); border-radius:12px; padding:12px 14px;">
          <div style="display:flex; justify-content:space-between; gap:10px; flex-wrap:wrap;">
            <div style="font-weight:700;"><%= m.getNombreUsuario() %></div>
            <div style="opacity:.75; font-size:13px;"><%= sdf.format(m.getFechaPublicacion()) %></div>
          </div>
          <div style="margin-top:8px; white-space:pre-wrap; line-height:1.4;">
            <%= m.getContenido().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;") %>
          </div>
        </div>
      <% } %>

      <% if (mensajes.isEmpty()) { %>
        <p style="opacity:.75;">Aún no hay mensajes en este tema. Sé el primero en publicar.</p>
      <% } %>
    </div>

  </div>
</div>

</body>
</html>
