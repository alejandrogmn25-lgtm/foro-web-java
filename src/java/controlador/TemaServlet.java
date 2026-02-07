package controlador;

import dao.MensajeDAO;
import dao.TemaDAO;
import modelo.Mensaje;
import modelo.Tema;
import modelo.Usuario;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/tema")
public class TemaServlet extends HttpServlet {

    private final TemaDAO temaDAO = new TemaDAO();
    private final MensajeDAO mensajeDAO = new MensajeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        Usuario u = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;

        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int idTema;
        try {
            idTema = Integer.parseInt(request.getParameter("id"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/foro");
            return;
        }

        Tema tema = temaDAO.obtenerPorId(idTema);
        if (tema == null) {
            response.sendRedirect(request.getContextPath() + "/foro");
            return;
        }

        List<Mensaje> mensajes = mensajeDAO.listarPorTema(idTema);

        request.setAttribute("tema", tema);
        request.setAttribute("mensajes", mensajes);

        request.getRequestDispatcher("tema.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        Usuario u = (sesion != null) ? (Usuario) sesion.getAttribute("usuario") : null;

        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int idTema;
        try {
            idTema = Integer.parseInt(request.getParameter("idTema"));
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/foro");
            return;
        }

        String contenido = request.getParameter("contenido");

        if (contenido == null || contenido.trim().isEmpty()) {
            // recargar con error
            Tema tema = temaDAO.obtenerPorId(idTema);
            request.setAttribute("tema", tema);
            request.setAttribute("mensajes", mensajeDAO.listarPorTema(idTema));
            request.setAttribute("error", "Escribe un mensaje antes de publicar.");
            request.getRequestDispatcher("tema.jsp").forward(request, response);
            return;
        }

        contenido = contenido.trim();
        if (contenido.length() > 500) {
            Tema tema = temaDAO.obtenerPorId(idTema);
            request.setAttribute("tema", tema);
            request.setAttribute("mensajes", mensajeDAO.listarPorTema(idTema));
            request.setAttribute("error", "Máximo 500 caracteres.");
            request.getRequestDispatcher("tema.jsp").forward(request, response);
            return;
        }

        boolean ok = mensajeDAO.publicar(u.getId(), idTema, contenido);

        if (!ok) {
            Tema tema = temaDAO.obtenerPorId(idTema);
            request.setAttribute("tema", tema);
            request.setAttribute("mensajes", mensajeDAO.listarPorTema(idTema));
            request.setAttribute("error", "No se pudo publicar. Intente de nuevo.");
            request.getRequestDispatcher("tema.jsp").forward(request, response);
            return;
        }

        // PRG
        response.sendRedirect(request.getContextPath() + "/tema?id=" + idTema);
    }
}
