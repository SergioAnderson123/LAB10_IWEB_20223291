<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="org.example.lab10_20223291.Dto.EventoListaDTO" %>
<!DOCTYPE html>
<html>
<head>
    <title>Crear Tipo de Ticket</title>
    <%@ include file="/WEB-INF/includes/headCss.jspf" %>
</head>
<body>
<div class="layout">
    <%@ include file="/WEB-INF/includes/navbar.jspf" %>
    <main class="main-content">
        <section class="card">
            <h1 class="page-title">Crear Tipo de Ticket</h1>

            <%
                String error = (String) request.getAttribute("error");
                if (error != null && !error.isEmpty()) {
            %>
                <div class="alert"><%= error %></div>
            <%
                }
            %>

            <form method="post" action="TicketTipoServlet" class="form-grid">
                <label for="idEvento">Evento</label>
                <select id="idEvento" name="idEvento" required>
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
                <label for="nombre">Nombre</label>
                <input type="text" id="nombre" name="nombre" required>
                <label for="precio">Precio</label>
                <input type="number" id="precio" name="precio" step="0.01" min="0" required>
                <label for="cupoTotal">Cupo Total</label>
                <input type="number" id="cupoTotal" name="cupoTotal" min="0" required>
                <label for="cupoDisponible">Cupo Disponible</label>
                <input type="number" id="cupoDisponible" name="cupoDisponible" min="0" required>
                <div class="form-actions">
                    <input type="submit" class="btn" value="Crear">
                    <a href="TicketTipoServlet" class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </section>
    </main>
    <%@ include file="/WEB-INF/includes/footer.jspf" %>
</div>
</body>
</html>
