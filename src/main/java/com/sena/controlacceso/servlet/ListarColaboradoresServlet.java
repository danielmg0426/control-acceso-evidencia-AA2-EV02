package com.sena.controlacceso.servlet;

import com.sena.controlacceso.dao.ColaboradorDAO;
import com.sena.controlacceso.modelo.Colaborador;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/listarColaboradores")
public class ListarColaboradoresServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ColaboradorDAO dao = new ColaboradorDAO();
        List<Colaborador> lista = dao.obtenerColaboradores();

        request.setAttribute("colaboradores", lista);
        request.getRequestDispatcher("colaboradores.jsp").forward(request, response);
    }
}
