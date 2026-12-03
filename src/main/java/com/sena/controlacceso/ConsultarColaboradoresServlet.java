package com.sena.controlacceso;

import com.sena.controlacceso.dao.ColaboradorDAO;
import com.sena.controlacceso.modelo.Colaborador;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ConsultarColaboradoresServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Instancia del DAO para acceder a la base de datos
        ColaboradorDAO dao = new ColaboradorDAO();
        
        // Obtener la lista de colaboradores
        List<Colaborador> lista = dao.obtenerColaboradores();
        
        // Pasar la lista como atributo a la vista JSP
        request.setAttribute("colaboradores", lista);
        
        // Redirigir hacia la página consultar.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("consultar.jsp");
        dispatcher.forward(request, response);
    }
}
