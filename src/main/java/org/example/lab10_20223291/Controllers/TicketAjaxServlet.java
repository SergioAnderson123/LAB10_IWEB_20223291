package org.example.lab10_20223291.Controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.lab10_20223291.Dto.TicketTipoOptionDTO;
import org.example.lab10_20223291.Daos.TicketTipoDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "TicketAjaxServlet", value = "/TicketAjaxServlet")
public class TicketAjaxServlet extends HttpServlet {
    
    private TicketTipoDAO ticketTipoDAO = new TicketTipoDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        String idEventoStr = request.getParameter("idEvento");
        if (idEventoStr == null || idEventoStr.isEmpty()) {
            response.getWriter().write("<option value=''>Seleccione un evento primero</option>");
            return;
        }
        
        try {
            int idEvento = Integer.parseInt(idEventoStr);
            List<TicketTipoOptionDTO> tickets = ticketTipoDAO.listarPorEvento(idEvento);

            PrintWriter out = response.getWriter();
            if (tickets.isEmpty()) {
                out.write("<option value=''>No hay tickets disponibles para este evento</option>");
            } else {
                for (TicketTipoOptionDTO ticket : tickets) {
                    out.write(String.format("<option value='%d'>%s (Cupo: %d, Precio: %.2f)</option>",
                            ticket.getIdTicketTipo(),
                            ticket.getNombre(),
                            ticket.getCupoDisponible(),
                            ticket.getPrecio().doubleValue()));
                }
            }
        } catch (NumberFormatException e) {
            response.getWriter().write("<option value=''>Error al procesar el evento</option>");
        }
    }
}

