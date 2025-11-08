<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="org.example.lab10_20223291.Dto.EventoListaDTO" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Eventos</title>
    <%@ include file="/WEB-INF/includes/headCss.jspf" %>
</head>
<body>
<div class="layout">
    <%@ include file="/WEB-INF/includes/navbar.jspf" %>
    <main class="main-content">
        <h1 class="page-title">Eventos</h1>

        <div class="page-actions">
            <a href="#formEvento" class="btn">Añadir Evento</a>
        </div>

        <section class="card">
            <h2>Registrar Evento</h2>
            <form id="formEvento" method="post" action="EventoServlet" class="form-grid">
                <input type="hidden" name="action" value="crear">
                <label for="titulo">Título</label>
                <input type="text" id="titulo" name="titulo" required>
                <label for="descripcion">Descripción</label>
                <input type="text" id="descripcion" name="descripcion">
                <label for="fecha">Fecha</label>
                <input type="date" id="fecha" name="fecha" required>
                <label for="lugar">Lugar</label>
                <input type="text" id="lugar" name="lugar" required>
                <div class="form-actions">
                    <input type="submit" class="btn" value="Registrar Evento">
                </div>
            </form>
        </section>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null && !error.isEmpty()) {
        %>
            <div class="alert"><%= error %></div>
        <%
            }
        %>

        <section class="table-responsive">
            <table>
                <thead>
                <tr>
                    <th>Título</th>
                    <th>Descripción</th>
                    <th>Fecha</th>
                    <th>Lugar</th>
                    <th>Acciones</th>
                </tr>
                </thead>
                <tbody>
                <%
                    ArrayList<EventoListaDTO> listaEventos = (ArrayList<EventoListaDTO>) request.getAttribute("listaEventos");
                    if (listaEventos != null) {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        for (EventoListaDTO evento : listaEventos) {
                %>
                    <tr>
                        <td><%= evento.getTitulo() %></td>
                        <td><%= evento.getDescripcion() != null ? evento.getDescripcion() : "" %></td>
                        <td><%= evento.getFecha() != null ? sdf.format(evento.getFecha()) : "" %></td>
                        <td><%= evento.getLugar() %></td>
                        <td class="actions">
                            <a class="btn btn-secondary" href="EventoServlet?action=eliminar&id=<%= evento.getIdEvento() %>">Eliminar</a>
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
