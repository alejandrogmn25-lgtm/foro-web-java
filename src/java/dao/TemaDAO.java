package dao;

import modelo.Tema;
import util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TemaDAO {

    public List<Tema> listarTemas() {
        List<Tema> lista = new ArrayList<>();

        String sql =
            "SELECT t.id, t.titulo, t.descripcion, t.id_usuario, t.fecha_creacion, " +
            "u.nombre AS autor, " +
            "(SELECT COUNT(*) FROM mensajes m WHERE m.id_tema = t.id) AS total_mensajes " +
            "FROM temas t " +
            "JOIN usuarios u ON u.id = t.id_usuario " +
            "ORDER BY t.fecha_creacion DESC";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Tema t = new Tema();
                t.setId(rs.getInt("id"));
                t.setTitulo(rs.getString("titulo"));
                t.setDescripcion(rs.getString("descripcion"));
                t.setIdUsuario(rs.getInt("id_usuario"));
                t.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                t.setAutor(rs.getString("autor"));
                t.setTotalMensajes(rs.getInt("total_mensajes"));
                lista.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean insertarTema(Tema t) {
        String sql = "INSERT INTO temas (titulo, descripcion, id_usuario) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getTitulo());
            ps.setString(2, t.getDescripcion());
            ps.setInt(3, t.getIdUsuario());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public Tema obtenerPorId(int idTema) {
    String sql =
        "SELECT t.id, t.titulo, t.descripcion, t.id_usuario, t.fecha_creacion, " +
        "u.nombre AS autor " +
        "FROM temas t " +
        "JOIN usuarios u ON u.id = t.id_usuario " +
        "WHERE t.id = ?";

    try (Connection conn = ConexionBD.getConexion();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, idTema);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                Tema t = new Tema();
                t.setId(rs.getInt("id"));
                t.setTitulo(rs.getString("titulo"));
                t.setDescripcion(rs.getString("descripcion"));
                t.setIdUsuario(rs.getInt("id_usuario"));
                t.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
                t.setAutor(rs.getString("autor"));
                return t;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}

}
