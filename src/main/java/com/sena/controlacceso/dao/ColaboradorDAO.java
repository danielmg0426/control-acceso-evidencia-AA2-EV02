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

            conexion = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/control_de_acceso_biometrico",
                    "root",
                    "S@lo26044"
            );

            System.out.println("✅ Conexión establecida con MySQL");

        } catch (Exception e) {

            System.out.println("❌ Error de conexión");

            e.printStackTrace();
        }
    }

    // =============================
    // GUARDAR COLABORADOR
    // =============================

    public boolean guardarColaborador(Colaborador c) {

        try {

            String sql =
                    "INSERT INTO colaboradores " +
                    "(nombre, apellido, telefono, correo_electronico, estado, rol, horario) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellido());
            ps.setString(3, c.getTelefono());
            ps.setString(4, c.getCorreo());
            ps.setInt(5, c.getEstado());
            ps.setString(6, c.getRol());
            ps.setString(7, c.getHorario());

            ps.executeUpdate();

            ps.close();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    // =============================
    // LISTAR COLABORADORES
    // =============================

    public List<Colaborador> obtenerColaboradores() {

        List<Colaborador> lista = new ArrayList<>();

        try {

            String sql = "SELECT * FROM colaboradores";

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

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

            rs.close();
            ps.close();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }

    // =============================
    // BUSCAR POR ID
    // =============================

    public Colaborador buscarPorId(int id) {

        Colaborador c = null;

        try {

            String sql =
                    "SELECT * FROM colaboradores WHERE id_colaborador = ?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                c = new Colaborador();

                c.setId(rs.getInt("id_colaborador"));
                c.setNombre(rs.getString("nombre"));
                c.setApellido(rs.getString("apellido"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo_electronico"));
                c.setRol(rs.getString("rol"));
                c.setEstado(rs.getInt("estado"));
                c.setHorario(rs.getString("horario"));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return c;
    }

    // =============================
    // ELIMINAR COLABORADOR
    // =============================

    public boolean eliminarColaborador(int id) {

        try {

            String sql =
                    "DELETE FROM colaboradores WHERE id_colaborador = ?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            ps.close();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();

            return false;
        }
    }

    // =============================
    // CERRAR CONEXIÓN
    // =============================

    public void cerrarConexion() {

        try {

            if (conexion != null && !conexion.isClosed()) {

                conexion.close();

                System.out.println("✅ Conexión cerrada");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}