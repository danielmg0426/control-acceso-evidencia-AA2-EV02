
package com.sena.controlacceso.dao;

import com.sena.controlacceso.modelo.Colaborador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ColaboradorDAO {

    private Connection conexion;

    public ColaboradorDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = System.getenv("DB_URL");
            String usuario = System.getenv("DB_USER");
            String clave = System.getenv("DB_PASSWORD");

            if (url == null || usuario == null || clave == null) {
                throw new SQLException(
                    "Faltan las variables de conexión a MySQL"
                );
            }

            conexion = DriverManager.getConnection(url, usuario, clave);

            System.out.println("Conexión establecida con MySQL");

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    // GUARDAR COLABORADOR
    public boolean guardarColaborador(Colaborador c) {

        if (conexion == null) return false;

        String sql = "INSERT INTO colaboradores "
                + "(nombre, apellido, telefono, correo_electronico, estado, rol, horario) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setInt(5, c.getEstado());
            ps.setString(6, c.getRol());
            ps.setString(7, c.getHorario());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }

    // LISTAR COLABORADORES
    public List<Colaborador> obtenerColaboradores() {

        if (conexion == null) {
            throw new IllegalStateException("No hay conexión con MySQL");
        }

        List<Colaborador> lista = new ArrayList<>();

        String sql = "SELECT * FROM colaboradores";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Colaborador c = new Colaborador();

                c.setId(rs.getInt("id_colaborador"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo_electronico"));
                c.setRol(rs.getString("rol"));
                c.setEstado(rs.getInt("estado"));
                c.setHorario(rs.getString("horario"));

                lista.add(c);
            }

            return lista;

        } catch (SQLException e) {
            throw new IllegalStateException(
                "Error al consultar colaboradores", e
            );
        }
    }

    // BUSCAR COLABORADOR POR ID
    public Colaborador buscarPorId(int id) {

        if (conexion == null) return null;

        String sql = "SELECT * FROM colaboradores WHERE id_colaborador = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Colaborador c = new Colaborador();

                    c.setId(rs.getInt("id_colaborador"));
                    c.setNombre(rs.getString("nombre"));
                    c.setApellido(rs.getString("apellido"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setCorreo(rs.getString("correo_electronico"));
                    c.setRol(rs.getString("rol"));
                    c.setEstado(rs.getInt("estado"));
                    c.setHorario(rs.getString("horario"));

                    return c;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }

        return null;
    }

    // ELIMINAR COLABORADOR
    public boolean eliminarColaborador(int id) {

        if (conexion == null) return false;

        String sql = "DELETE FROM colaboradores WHERE id_colaborador = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    // CERRAR CONEXIÓN
    public void cerrarConexion() {

        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }

        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
