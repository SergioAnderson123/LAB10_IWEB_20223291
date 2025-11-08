package org.example.lab10_20223291.Controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10_20223291.Daos.EventoDAO;
import org.example.lab10_20223291.Daos.ReservaItemDAO;
import org.example.lab10_20223291.Daos.TicketTipoDAO;
import org.example.lab10_20223291.Daos.UsuarioDAO;
import org.example.lab10_20223291.Dto.EventoListaDTO;
import org.example.lab10_20223291.Dto.ReservaCrearDTO;
import org.example.lab10_20223291.Dto.TicketDetalleDTO;
import org.example.lab10_20223291.Dto.UsuarioListaDTO;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet(name = "ReservaItemServlet", value = "/ReservaItemServlet")
public class ReservaItemServlet extends HttpServlet {

    private final ReservaItemDAO reservaItemDAO = new ReservaItemDAO();
    private final EventoDAO eventoDAO = new EventoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final TicketTipoDAO ticketTipoDAO = new TicketTipoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("eliminar".equals(action)) {
            try {
                int idItem = Integer.parseInt(request.getParameter("id"));
                reservaItemDAO.eliminar(idItem);
            } catch (SQLException | NumberFormatException e) {
                e.printStackTrace();
            }
            response.sendRedirect("ReservaItemServlet");
            return;
        }

        if ("nuevo".equals(action)) {
            request.setAttribute("listaEventos", eventoDAO.listarTodos());
            request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
            request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
            return;
        }

        request.setAttribute("listaReservas", reservaItemDAO.listarTodos());
        request.getRequestDispatcher("reservas/lista.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
            int idEvento = Integer.parseInt(request.getParameter("idEvento"));
            int idTicketTipo = Integer.parseInt(request.getParameter("idTicketTipo"));
            int cantidad = Integer.parseInt(request.getParameter("cantidad"));

            TicketDetalleDTO ticketTipo = ticketTipoDAO.obtenerPorId(idTicketTipo);
            if (ticketTipo == null) {
                request.setAttribute("error", "Ticket no encontrado");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            if (ticketTipo.getIdEvento() != idEvento) {
                request.setAttribute("error", "El ticket seleccionado no pertenece al evento elegido");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            EventoListaDTO evento = eventoDAO.obtenerPorId(idEvento);
            if (evento == null) {
                request.setAttribute("error", "Evento no encontrado");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            if (ticketTipo.getCupoDisponible() < 0) {
                request.setAttribute("error", "El cupo disponible debe ser mayor o igual a 0");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            if (cantidad > ticketTipo.getCupoDisponible()) {
                request.setAttribute("error", "La cantidad de tickets debe ser menor o igual al cupo disponible");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            Date fechaActual = new Date(System.currentTimeMillis());
            if (evento.getFecha() != null && evento.getFecha().compareTo(fechaActual) < 0) {
                request.setAttribute("error", "La fecha del evento debe ser mayor o igual a la fecha actual");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            UsuarioListaDTO usuario = usuarioDAO.obtenerPorId(idUsuario);
            if (usuario == null) {
                request.setAttribute("error", "Usuario no encontrado");
                request.setAttribute("listaEventos", eventoDAO.listarTodos());
                request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
                request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
                return;
            }

            ReservaCrearDTO reservaItem = new ReservaCrearDTO();
            reservaItem.setIdUsuario(idUsuario);
            reservaItem.setIdTicketTipo(idTicketTipo);
            reservaItem.setCantidad(cantidad);

            reservaItemDAO.crear(reservaItem);
            response.sendRedirect("ReservaItemServlet");
        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al crear la reserva: " + e.getMessage());
            request.setAttribute("listaEventos", eventoDAO.listarTodos());
            request.setAttribute("listaUsuarios", usuarioDAO.listarTodos());
            request.getRequestDispatcher("reservas/formulario.jsp").forward(request, response);
        }
    }
}

