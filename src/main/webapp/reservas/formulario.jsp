<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="org.example.lab10_20223291.Dto.EventoListaDTO" %>
<%@ page import="org.example.lab10_20223291.Dto.UsuarioListaDTO" %>
<!DOCTYPE html>
<html>
<head>
    <title>Añadir Reserva</title>
    <%@ include file="/WEB-INF/includes/headCss.jspf" %>
    <script>
        function cargarTickets() {
            var idEvento = document.getElementById("idEvento").value;
            var selectTicket = document.getElementById("idTicketTipo");

            if (idEvento) {
                var xhr = new XMLHttpRequest();
                xhr.open("GET", "TicketAjaxServlet?idEvento=" + idEvento, true);
                xhr.onreadystatechange = function() {
                    if (xhr.readyState === 4 && xhr.status === 200) {
                        selectTicket.innerHTML = xhr.responseText;
                        selectTicket.disabled = false;
                    }
                };
                xhr.send();
            } else {
                selectTicket.innerHTML = "<option value=''>Primero seleccione un evento</option>";
                selectTicket.disabled = true;
            }
        }
    </script>
</head>
<body>
<div class="layout">
    <%@ include file="/WEB-INF/includes/navbar.jspf" %>
    <main class="main-content">
        <section class="card">
            <h1 class="page-title">Añadir Reserva</h1>

            <%
                String error = (String) request.getAttribute("error");
                if (error != null && !error.isEmpty()) {
            %>
                <div class="alert"><%= error %></div>
            <%
                }
            %>

            <form method="post" action="ReservaItemServlet" class="form-grid">
                <label for="idUsuario">Usuario</label>
                <select id="idUsuario" name="idUsuario" required>
                    <option value="">Seleccione un usuario</option>
                    <%
                        ArrayList<UsuarioListaDTO> listaUsuarios = (ArrayList<UsuarioListaDTO>) request.getAttribute("listaUsuarios");
                        if (listaUsuarios != null) {
                            for (UsuarioListaDTO usuario : listaUsuarios) {
                    %>
                        <option value="<%= usuario.getIdUsuario() %>"><%= usuario.getNombres() %> <%= usuario.getApellidos() %> (<%= usuario.getEmail() %>)</option>
                    <%
                            }
                        }
                    %>
                </select>
                <label for="idEvento">Evento</label>
                <select id="idEvento" name="idEvento" required onchange="cargarTickets()">
                    <option value="">Seleccione un evento</option>
                    <%
                        ArrayList<EventoListaDTO> listaEventos = (ArrayList<EventoListaDTO>) request.getAttribute("listaEventos");
                        if (listaEventos != null) {
                            for (EventoListaDTO evento : listaEventos) {
                    %>
                        <option value="<%= evento.getIdEvento() %>"><%= evento.getTitulo() %></option>
                    <%
                            }
                        }
                    %>
                </select>
                <label for="idTicketTipo">Ticket</label>
                <select id="idTicketTipo" name="idTicketTipo" required disabled>
                    <option value="">Primero seleccione un evento</option>
                </select>
                <label for="cantidad">Cantidad</label>
                <input type="number" id="cantidad" name="cantidad" min="1" required>
                <div class="form-actions">
                    <input type="submit" class="btn" value="Crear Reserva">
                    <a href="ReservaItemServlet" class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </section>
    </main>
    <%@ include file="/WEB-INF/includes/footer.jspf" %>
</div>
</body>
</html>
