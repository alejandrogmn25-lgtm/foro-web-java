<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilos.css">
</head>
<body>

<div class="page">
    <div class="card">
        <h2>Crear cuenta</h2>
        <p class="subtitle">Regístrate para participar en el foro.</p>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="alert"><%= error %></div>
        <%
            }
            String nombreIngresado = (String) request.getAttribute("nombreIngresado");
            String correoIngresado = (String) request.getAttribute("correoIngresado");
        %>

        <form action="<%= request.getContextPath() %>/registro" method="post">
            <label>Nombre</label>
            <input type="text" name="nombre" placeholder="Tu nombre"
                   value="<%= nombreIngresado != null ? nombreIngresado : "" %>" required>

            <label>Correo</label>
            <input type="email" name="correo" placeholder="ej: usuario@correo.com"
                   value="<%= correoIngresado != null ? correoIngresado : "" %>" required>

            <label>Contraseña</label>
            <input type="password" name="password" placeholder="Mínimo 4 caracteres" required>

            <label>Confirmar contraseña</label>
            <input type="password" name="password2" placeholder="Repite tu contraseña" required>

            <button type="submit">Registrarme</button>
        </form>

        <div class="helper">
            ¿Ya tienes cuenta? <a href="login.jsp">Inicia sesión</a>
        </div>
    </div>
</div>

</body>

</html>
