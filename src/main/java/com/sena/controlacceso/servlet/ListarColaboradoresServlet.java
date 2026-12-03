
package com.sena.controlacceso.servlet;

import com.sena.controlacceso.dao.ColaboradorDAO;
import com.sena.controlacceso.modelo.Colaborador;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/listarColaboradores")
public class ListarColaboradoresServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ColaboradorDAO dao = new ColaboradorDAO();

        try {
            List<Colaborador> lista = dao.obtenerColaboradores();

            if (lista == null) {
                response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
                );
                response.getWriter().print(
                    "{\"mensaje\":\"Error al consultar colaboradores\"}"
                );
                return;
            }

            PrintWriter out = response.getWriter();
            out.print("[");

            for (int i = 0; i < lista.size(); i++) {
                Colaborador c = lista.get(i);

                out.print("{");
                out.print("\"id\":" + c.getId() + ",");
                out.print("\"nombre\":\"" + escapar(c.getNombre()) + "\",");
                out.print("\"apellido\":\"" + escapar(c.getApellido()) + "\",");
                out.print("\"telefono\":\"" + escapar(c.getTelefono()) + "\",");
                out.print("\"correo\":\"" + escapar(c.getCorreo()) + "\",");
                out.print("\"rol\":\"" + escapar(c.getRol()) + "\",");
                out.print("\"estado\":" + c.getEstado() + ",");
                out.print("\"horario\":\"" + escapar(c.getHorario()) + "\"");
                out.print("}");

                if (i < lista.size() - 1) {
                    out.print(",");
                }
            }

            out.print("]");

        } catch (Exception e) {
            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
            response.getWriter().print(
                "{\"mensaje\":\"Error interno al consultar colaboradores\"}"
            );

        } finally {
            dao.cerrarConexion();
        }
    }

    private String escapar(String valor) {
        if (valor == null) {
            return "";
        }

        return valor.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r");
    }
}
