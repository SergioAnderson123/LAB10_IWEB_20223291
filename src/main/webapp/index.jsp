<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Lab 10 - Sistema de Eventos</title>
    <%@ include file="/WEB-INF/includes/headCss.jspf" %>
</head>
<body>
<div class="layout">
    <%@ include file="/WEB-INF/includes/navbar.jspf" %>
    <main class="main-content">
        <section class="card">
            <h1 class="page-title">Sistema de Gestión de Eventos</h1>
            <p>Selecciona una sección para comenzar a administrar el sistema.</p>
            <ul class="link-list">
                <li><a class="btn" href="EventoServlet">Lista de Eventos</a></li>
                <li><a class="btn" href="TicketTipoServlet">Lista de Tickets</a></li>
                <li><a class="btn" href="ReservaItemServlet">Lista de Reservas</a></li>
            </ul>
        </section>
    </main>
    <%@ include file="/WEB-INF/includes/footer.jspf" %>
</div>
</body>
</html>
