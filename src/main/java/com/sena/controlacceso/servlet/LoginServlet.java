
package com.sena.controlacceso.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        // Validar que los campos no estén vacíos
        if (usuario == null || usuario.trim().isEmpty()
                || clave == null || clave.trim().isEmpty()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write(
                "{\"error\":\"Debe ingresar usuario y contraseña\"}"
            );
            return;
        }

        // Validar las credenciales de acceso
        if ("admin".equals(usuario) && "1234".equals(clave)) {

            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().write(
                "{\"mensaje\":\"Autenticacion satisfactoria\",\"autenticado\":true}"
            );

        } else {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write(
                "{\"mensaje\":\"Credenciales incorrectas\",\"autenticado\":false}"
            );
        }
    }
}
