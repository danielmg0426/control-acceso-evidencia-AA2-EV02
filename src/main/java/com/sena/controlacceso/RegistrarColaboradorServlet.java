package com.sena.controlacceso;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class RegistrarColaboradorServlet
 */
@WebServlet("/RegistrarColaboradorServlet")
public class RegistrarColaboradorServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public RegistrarColaboradorServlet() {
        super();
    }

    // Método GET (opcional, para pruebas)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<h2>Servlet activo con GET</h2>");
    }

    // Método POST (recibe datos del formulario)
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Capturar datos del formulario
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String cargo = request.getParameter("cargo");
        String horario = request.getParameter("horario");
        String telefono = request.getParameter("telefono");
        String correo = request.getParameter("correo_electronico");

        // Mostrar mensaje de confirmación
        out.println("<!DOCTYPE html>");
        out.println("<html lang='es'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Registro Exitoso</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; margin: 40px; background-color: #f9f9f9; }");
        out.println(".contenedor { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px #ccc; max-width: 500px; margin: auto; }");
        out.println("h2 { color: #2e7d32; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='contenedor'>");
        out.println("<h2>Registro exitoso</h2>");
        out.println("<p><strong>Nombre:</strong> " + nombre + "</p>");
        out.println("<p><strong>Apellido:</strong> " + apellido + "</p>");
        out.println("<p><strong>Cargo:</strong> " + cargo + "</p>");
        out.println("<p><strong>Horario:</strong> " + horario + "</p>");
        out.println("<p><strong>Teléfono:</strong> " + telefono + "</p>");
        out.println("<p><strong>Correo:</strong> " + correo + "</p>");
        out.println("<br><a href='registro.jsp'>Volver al formulario</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
