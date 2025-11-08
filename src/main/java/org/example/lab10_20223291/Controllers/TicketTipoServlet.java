package org.example.lab10_20223291.Controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10_20223291.Daos.EventoDAO;
import org.example.lab10_20223291.Daos.TicketTipoDAO;
import org.example.lab10_20223291.Dto.EventoListaDTO;
import org.example.lab10_20223291.Dto.TicketTipoCrearDTO;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

@WebServlet(name = "TicketTipoServlet", value = "/TicketTipoServlet")
public class TicketTipoServlet extends HttpServlet {

    private final TicketTipoDAO ticketTipoDAO = new TicketTipoDAO();
    private final EventoDAO eventoDAO = new EventoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("eliminar".equals(action)) {
            try {
                int idTicketTipo = Integer.parseInt(request.getParameter("id"));
                ticketTipoDAO.eliminar(idTicketTipo);
            } catch (SQLException | NumberFormatException e) {
                e.printStackTrace();
            }
            response.sendRedirect("TicketTipoServlet");
            return;
        }

        if ("nuevo".equals(action)) {
            request.setAttribute("listaEventos", eventoDAO.listarTodos());
            request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
            return;
        }

        request.setAttribute("listaTickets", ticketTipoDAO.listarTodos());
        request.getRequestDispatcher("tickets/lista.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int idEvento = Integer.parseInt(request.getParameter("idEvento"));
            EventoListaDTO evento = eventoDAO.obtenerPorId(idEvento);
            if (evento == null) {
                request.setAttribute("error", "Evento no encontrado");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
                return;
            }

            TicketTipoCrearDTO ticketTipo = new TicketTipoCrearDTO();
            ticketTipo.setIdEvento(idEvento);
            ticketTipo.setNombre(request.getParameter("nombre"));
            ticketTipo.setPrecio(new BigDecimal(request.getParameter("precio")));
            ticketTipo.setCupoTotal(Integer.parseInt(request.getParameter("cupoTotal")));
            ticketTipo.setCupoDisponible(Integer.parseInt(request.getParameter("cupoDisponible")));

            if (ticketTipo.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
                request.setAttribute("error", "El precio debe ser mayor o igual a 0");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
                return;
            }

            if (ticketTipo.getCupoTotal() < 0) {
                request.setAttribute("error", "El cupo total debe ser mayor o igual a 0");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
                return;
            }

            if (ticketTipo.getCupoDisponible() < 0) {
                request.setAttribute("error", "El cupo disponible debe ser mayor o igual a 0");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
                return;
            }

            if (ticketTipo.getCupoDisponible() > ticketTipo.getCupoTotal()) {
                request.setAttribute("error", "El cupo disponible debe ser menor o igual al cupo total");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
                return;
            }

            ticketTipoDAO.crear(ticketTipo);
            response.sendRedirect("TicketTipoServlet");
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al crear el ticket: " + e.getMessage());
            request.setAttribute("listaEventos", eventoDAO.listarTodos());
            request.getRequestDispatcher("tickets/formulario.jsp").forward(request, response);
        }
    }
}

