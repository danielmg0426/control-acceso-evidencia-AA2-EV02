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

    public RegistrarColaboradorServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<h2>Servlet activo con GET</h2>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // Capturar datos enviados desde el formulario
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String cargo = request.getParameter("cargo");

        String horarioInicio =
                request.getParameter("horario_inicio");

        String horarioFin =
                request.getParameter("horario_fin");

        String horario =
                horarioInicio + " - " + horarioFin;

        String telefono =
                request.getParameter("telefono");

        String correo =
                request.getParameter("correo_electronico");

        // Crear objeto colaborador
        Colaborador colaborador = new Colaborador();

        colaborador.setNombre(nombre);
        colaborador.setApellido(apellido);
        colaborador.setTelefono(telefono);
        colaborador.setCorreo(correo);

        // En tu BD la columna se llama rol
        colaborador.setRol(cargo);

        colaborador.setHorario(horario);

        // Activo por defecto
        colaborador.setEstado(1);

        // Guardar en MySQL
        ColaboradorDAO dao = new ColaboradorDAO();

        boolean guardado =
                dao.guardarColaborador(colaborador);

        out.println("<!DOCTYPE html>");
        out.println("<html lang='es'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Registro de Colaborador</title>");

        out.println("<style>");
        out.println("body{font-family:Arial;background:#f4f4f4;padding:40px;}");
        out.println(".contenedor{background:white;padding:25px;border-radius:10px;max-width:600px;margin:auto;box-shadow:0 0 15px #ccc;}");
        out.println("h2{text-align:center;}");
        out.println("a{text-decoration:none;color:#0d6efd;font-weight:bold;}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='contenedor'>");

        if (guardado) {

            out.println("<h2 style='color:green;'>✅ Colaborador registrado correctamente</h2>");

            out.println("<p><strong>Nombre:</strong> " + nombre + "</p>");
            out.println("<p><strong>Apellido:</strong> " + apellido + "</p>");
            out.println("<p><strong>Cargo:</strong> " + cargo + "</p>");
            out.println("<p><strong>Horario:</strong> " + horario + "</p>");
            out.println("<p><strong>Teléfono:</strong> " + telefono + "</p>");
            out.println("<p><strong>Correo:</strong> " + correo + "</p>");

        } else {

            out.println("<h2 style='color:red;'>❌ Error al guardar colaborador en la base de datos</h2>");
        }

        out.println("<br>");
        out.println("<a href='registro.jsp'>Registrar otro colaborador</a>");
        out.println("<br><br>");
        out.println("<a href='listarColaboradores'>Ver colaboradores registrados</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}