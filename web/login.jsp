<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilos.css">
</head>
<body>
  <div class="page">
    <div class="login-box">
      <h2>Iniciar sesión</h2>

      <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
      %>
        <p class="error"><%= error %></p>
      <%
        }
      %>

      <form action="<%= request.getContextPath() %>/login" method="post">
        <label>Correo</label>
        <input type="email" name="correo" required>

        <label>Contraseña</label>
        <input type="password" name="password" required>

        <button type="submit">Entrar</button>
      </form>

      <p class="helper">¿No tienes cuenta? <a href="<%= request.getContextPath() %>/registro.jsp">Regístrate</a></p>
    </div>
  </div>
</body>

</html>
