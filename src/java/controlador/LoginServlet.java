package controlador;

import dao.UsuarioDAO;
import modelo.Usuario;
import util.Seguridad;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        if (correo == null || correo.isBlank() ||
            password == null || password.isBlank()) {

            request.setAttribute("error", "Complete todos los campos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        String hash = Seguridad.sha256(password);

        Usuario usuario = dao.login(correo.trim(), hash);

        if (usuario != null) {
            HttpSession sesion = request.getSession(true);
            sesion.setAttribute("usuario", usuario);
            response.sendRedirect("perfil.jsp");
        } else {
            request.setAttribute("error", "Correo o contraseña incorrectos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
