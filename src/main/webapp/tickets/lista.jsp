<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="org.example.lab10_20223291.Dto.TicketListaDTO" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Tickets</title>
    <%@ include file="/WEB-INF/includes/headCss.jspf" %>
</head>
<body>
<div class="layout">
    <%@ include file="/WEB-INF/includes/navbar.jspf" %>
    <main class="main-content">
        <h1 class="page-title">Tickets</h1>

        <div class="page-actions">
            <a href="TicketTipoServlet?action=nuevo" class="btn">Crear tipo de ticket</a>
        </div>

        <section class="table-responsive">
            <table>
                <thead>
                <tr>
                    <th>Título del Evento</th>
                    <th>Descripción</th>
                    <th>Fecha</th>
                    <th>Lugar</th>
                    <th>Nombre del Ticket</th>
                    <th>Precio</th>
                    <th>Cupo Disponible</th>
                    <th>Acciones</th>
                </tr>
                </thead>
                <tbody>
                <%
                    ArrayList<TicketListaDTO> listaTickets = (ArrayList<TicketListaDTO>) request.getAttribute("listaTickets");
                    if (listaTickets != null) {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        for (TicketListaDTO ticket : listaTickets) {
                %>
                    <tr>
                        <td><%= ticket.getTituloEvento() %></td>
                        <td><%= ticket.getDescripcionEvento() != null ? ticket.getDescripcionEvento() : "" %></td>
                        <td><%= ticket.getFechaEvento() != null ? sdf.format(ticket.getFechaEvento()) : "" %></td>
                        <td><%= ticket.getLugarEvento() %></td>
                        <td><%= ticket.getNombreTicket() %></td>
                        <td><%= ticket.getPrecio() %></td>
                        <td><%= ticket.getCupoDisponible() %></td>
                        <td class="actions">
                            <a class="btn btn-secondary" href="TicketTipoServlet?action=eliminar&id=<%= ticket.getIdTicketTipo() %>">Eliminar</a>
                        </td>
                    </tr>
                <%
                        }
                    }
                %>
                </tbody>
            </table>
        </section>

        <div class="page-actions">
            <a href="index.jsp" class="btn btn-secondary">Volver al inicio</a>
        </div>
    </main>
    <%@ include file="/WEB-INF/includes/footer.jspf" %>
</div>
</body>
</html>
