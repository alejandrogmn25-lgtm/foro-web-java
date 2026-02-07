package modelo;

import java.sql.Timestamp;

public class Tema {
    private int id;
    private String titulo;
    private String descripcion;
    private int idUsuario;
    private Timestamp fechaCreacion;

    // extras para vista
    private String autor;
    private int totalMensajes;

    public Tema() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public Timestamp getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Timestamp fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getTotalMensajes() { return totalMensajes; }
    public void setTotalMensajes(int totalMensajes) { this.totalMensajes = totalMensajes; }
}
