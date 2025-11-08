package org.example.lab10_20223291.Controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10_20223291.Daos.EventoDAO;
import org.example.lab10_20223291.Dto.EventoCrearDTO;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet(name = "EventoServlet", value = "/EventoServlet")
public class EventoServlet extends HttpServlet {

    private final EventoDAO eventoDAO = new EventoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("eliminar".equals(action)) {
            try {
                int idEvento = Integer.parseInt(request.getParameter("id"));
                eventoDAO.eliminar(idEvento);
            } catch (SQLException | NumberFormatException e) {
                e.printStackTrace();
            }
            response.sendRedirect("EventoServlet");
            return;
        }

        request.setAttribute("listaEventos", eventoDAO.listarTodos());
        request.getRequestDispatcher("eventos/lista.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("crear".equals(action)) {
            try {
                EventoCrearDTO evento = new EventoCrearDTO();
                evento.setTitulo(request.getParameter("titulo"));
                evento.setDescripcion(request.getParameter("descripcion"));
                evento.setFecha(Date.valueOf(request.getParameter("fecha")));
                evento.setLugar(request.getParameter("lugar"));
                Date fechaActual = new Date(System.currentTimeMillis());
                if (evento.getFecha().compareTo(fechaActual) < 0) {
                    request.setAttribute("error", "La fecha del evento debe ser mayor o igual a la fecha actual");
                    request.setAttribute("listaEventos", eventoDAO.listarTodos());
                    request.getRequestDispatcher("eventos/lista.jsp").forward(request, response);
                    return;
                }

                eventoDAO.crear(evento);
                response.sendRedirect("EventoServlet");
            } catch (SQLException e) {
                e.printStackTrace();
                request.setAttribute("error", "Error al crear el evento: " + e.getMessage());
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.getRequestDispatcher("eventos/lista.jsp").forward(request, response);
            }
        }
    }
}

