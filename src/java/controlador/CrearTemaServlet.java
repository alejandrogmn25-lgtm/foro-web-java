package controlador;

import dao.TemaDAO;
import modelo.Tema;
import modelo.Usuario;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/crear-tema")
public class CrearTemaServlet extends HttpServlet {

    private final TemaDAO temaDAO = new TemaDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        Usuario u = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;

        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String titulo = request.getParameter("titulo");
        String descripcion = request.getParameter("descripcion");

        if (titulo == null || titulo.trim().isEmpty() ||
            descripcion == null || descripcion.trim().isEmpty()) {
            request.setAttribute("error", "Completa título y descripción.");
            request.getRequestDispatcher("crear_tema.jsp").forward(request, response);
            return;
        }

        Tema t = new Tema();
        t.setTitulo(titulo.trim());
        t.setDescripcion(descripcion.trim());
        t.setIdUsuario(u.getId());

        boolean ok = temaDAO.insertarTema(t);

        if (!ok) {
            request.setAttribute("error", "No se pudo crear el tema. Intenta de nuevo.");
            request.getRequestDispatcher("crear_tema.jsp").forward(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/foro");
    }
}
