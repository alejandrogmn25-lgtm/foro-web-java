package controlador;

import dao.TemaDAO;
import modelo.Tema;
import modelo.Usuario;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/foro")
public class ForoServlet extends HttpServlet {

    private final TemaDAO temaDAO = new TemaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // seguridad: solo logueado (igual que tú)
        HttpSession sesion = request.getSession(false);
        Usuario u = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;

        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<Tema> temas = temaDAO.listarTemas();
        request.setAttribute("temas", temas);

        request.getRequestDispatcher("foro.jsp").forward(request, response);
    }
}
