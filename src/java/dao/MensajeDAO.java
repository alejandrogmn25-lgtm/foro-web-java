package dao;

import modelo.Mensaje;
import util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MensajeDAO {

    public boolean publicar(int idUsuario, int idTema, String contenido) {
        String sql = "INSERT INTO mensajes (id_usuario, id_tema, contenido) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            ps.setInt(2, idTema);
            ps.setString(3, contenido);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Mensaje> listarPorTema(int idTema) {
        String sql = """
            SELECT m.id, m.id_usuario, u.nombre, m.contenido, m.fecha_publicacion
            FROM mensajes m
            JOIN usuarios u ON u.id = m.id_usuario
            WHERE m.id_tema = ?
            ORDER BY m.fecha_publicacion ASC
        """;

        List<Mensaje> lista = new ArrayList<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTema);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Mensaje m = new Mensaje();
                    m.setId(rs.getInt("id"));
                    m.setIdUsuario(rs.getInt("id_usuario"));
                    m.setNombreUsuario(rs.getString("nombre"));
                    m.setContenido(rs.getString("contenido"));
                    m.setFechaPublicacion(rs.getTimestamp("fecha_publicacion"));
                    lista.add(m);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
