package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import util.Seguridad;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        String password = request.getParameter("password");
        String password2 = request.getParameter("password2");

        // Mantener valores si hay error
        request.setAttribute("nombreIngresado", nombre);
        request.setAttribute("correoIngresado", correo);

        if (nombre == null || nombre.isBlank() ||
            correo == null || correo.isBlank() ||
            password == null || password.isBlank() ||
            password2 == null || password2.isBlank()) {

            request.setAttribute("error", "Complete todos los campos.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        if (!password.equals(password2)) {
            request.setAttribute("error", "Las contraseñas no coinciden.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        if (password.length() < 4) {
            request.setAttribute("error", "La contraseña debe tener al menos 4 caracteres.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();

        if (dao.existeCorreo(correo.trim())) {
            request.setAttribute("error", "Ese correo ya está registrado.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        Usuario u = new Usuario();
        u.setNombre(nombre.trim());
        u.setCorreo(correo.trim());
        u.setPasswordHash(Seguridad.sha256(password));

        boolean ok = dao.registrar(u);

        if (ok) {
            // Auto-login después de registrar
            HttpSession sesion = request.getSession(true);
            sesion.setAttribute("usuario", u);
            response.sendRedirect("perfil.jsp");
        } else {
            request.setAttribute("error", "No se pudo registrar. Intente de nuevo.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        }
    }
}

