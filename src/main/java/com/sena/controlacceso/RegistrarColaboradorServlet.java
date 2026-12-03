
package com.sena.controlacceso;

import com.sena.controlacceso.dao.ColaboradorDAO;
import com.sena.controlacceso.modelo.Colaborador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/RegistrarColaboradorServlet")
public class RegistrarColaboradorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        // Recibir los datos del formulario
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String cargo = request.getParameter("cargo");
        String horarioInicio = request.getParameter("horario_inicio");
        String horarioFin = request.getParameter("horario_fin");
        String telefono = request.getParameter("telefono");
        String correo = request.getParameter("correo_electronico");

        // Validar campos obligatorios
        if (vacio(nombre) || vacio(apellido) ||
            vacio(cargo) || vacio(horarioInicio) ||
            vacio(horarioFin) || vacio(telefono) ||
            vacio(correo)) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.print("{\"mensaje\":\"Todos los campos son obligatorios\"}");
            return;
        }

        // Validar formato básico del correo
        if (!correo.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.print("{\"mensaje\":\"El correo electrónico no es válido\"}");
            return;
        }

        // Crear objeto colaborador
        Colaborador colaborador = new Colaborador();

        colaborador.setNombre(nombre.trim());
        colaborador.setApellido(apellido.trim());
        colaborador.setTelefono(telefono.trim());
        colaborador.setCorreo(correo.trim());
        colaborador.setRol(cargo.trim());
        colaborador.setHorario(
            horarioInicio.trim() + " - " + horarioFin.trim()
        );
        colaborador.setEstado(1);

        // Guardar en MySQL
        ColaboradorDAO dao = new ColaboradorDAO();

        boolean guardado = false;

        try {
            guardado = dao.guardarColaborador(colaborador);
        } finally {
            dao.cerrarConexion();
        }

        if (guardado) {

            response.setStatus(HttpServletResponse.SC_CREATED);

            out.print("{\"mensaje\":\"Colaborador registrado correctamente\"}");

        } else {

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            out.print("{\"mensaje\":\"No fue posible registrar el colaborador\"}");
        }
    }

    // Método para validar campos vacíos
    private boolean vacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
