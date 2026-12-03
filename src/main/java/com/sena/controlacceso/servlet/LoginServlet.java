package com.sena.controlacceso.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/*
 * Servicio web encargado del proceso de autenticación
 * de usuarios del Sistema de Control de Acceso Biométrico.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // Identificador de serialización de la clase
    private static final long serialVersionUID = 1L;

    /*
     * Método encargado de recibir la información enviada
     * desde el formulario de inicio de sesión.
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Obtiene el usuario digitado en el formulario
        String usuario =
                request.getParameter("usuario");

        // Obtiene la contraseña digitada en el formulario
        String clave =
                request.getParameter("clave");

        // Verifica si las credenciales son correctas
        if ("admin".equals(usuario)
                && "1234".equals(clave)) {

            // Configura el tipo de contenido de la respuesta
            response.setContentType("text/html;charset=UTF-8");

            // Muestra mensaje de autenticación satisfactoria
            response.getWriter().println(
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "<meta charset='UTF-8'>" +
            "<meta http-equiv='refresh' content='2;url=admin.jsp'>" +
            "<title>Login correcto</title>" +
            "<style>" +
            "body{" +
            "font-family:Arial;" +
            "background:#0f2027;" +
            "color:white;" +
            "text-align:center;" +
            "padding-top:200px;" +
            "}" +
            "h1{" +
            "color:#00ff99;" +
            "}" +
            "</style>" +
            "</head>" +
            "<body>" +
            "<h1>✅ Autenticación satisfactoria</h1>" +
            "<p>Redirigiendo al panel administrativo...</p>" +
            "</body>" +
            "</html>"
            );

        } else {

            // Configura el tipo de contenido de la respuesta
            response.setContentType("text/html;charset=UTF-8");

            // Muestra mensaje de error en la autenticación
            response.getWriter().println(
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "<meta charset='UTF-8'>" +
            "<meta http-equiv='refresh' content='2;url=index.jsp'>" +
            "<title>Error de autenticación</title>" +
            "<style>" +
            "body{" +
            "font-family:Arial;" +
            "background:#0f2027;" +
            "color:white;" +
            "text-align:center;" +
            "padding-top:200px;" +
            "}" +
            "h1{" +
            "color:red;" +
            "}" +
            "</style>" +
            "</head>" +
            "<body>" +
            "<h1>❌ Error en la autenticación</h1>" +
            "<p>Verifique sus credenciales...</p>" +
            "</body>" +
            "</html>"
            );
        }
    }
}