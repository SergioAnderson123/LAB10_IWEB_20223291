<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="org.example.lab10_20223291.Dto.ReservaListaDTO" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Reservas</title>
    <%@ include file="/WEB-INF/includes/headCss.jspf" %>
</head>
<body>
<div class="layout">
    <%@ include file="/WEB-INF/includes/navbar.jspf" %>
    <main class="main-content">
        <h1 class="page-title">Reservas</h1>

        <div class="page-actions">
            <a href="ReservaItemServlet?action=nuevo" class="btn">Añadir Reserva</a>
        </div>

        <section class="table-responsive">
            <table>
                <thead>
                <tr>
                    <th>Título del Evento</th>
                    <th>Fecha del Evento</th>
                    <th>Usuario</th>
                    <th>Email</th>
                    <th>Nombre del Ticket</th>
                    <th>Cantidad</th>
                    <th>Acciones</th>
                </tr>
                </thead>
                <tbody>
                <%
                    ArrayList<ReservaListaDTO> listaReservas = (ArrayList<ReservaListaDTO>) request.getAttribute("listaReservas");
                    if (listaReservas != null) {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        for (ReservaListaDTO reserva : listaReservas) {
                %>
                    <tr>
                        <td><%= reserva.getTituloEvento() %></td>
                        <td><%= reserva.getFechaEvento() != null ? sdf.format(reserva.getFechaEvento()) : "" %></td>
                        <td><%= reserva.getNombresUsuario() %> <%= reserva.getApellidosUsuario() %></td>
                        <td><%= reserva.getEmail() %></td>
                        <td><%= reserva.getNombreTicket() %></td>
                        <td><%= reserva.getCantidadReservas() %></td>
                        <td class="actions">
                            <a class="btn btn-secondary" href="ReservaItemServlet?action=eliminar&id=<%= reserva.getIdItem() %>">Eliminar</a>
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
