package org.example.lab10_20223291.Daos;

import org.example.lab10_20223291.Dto.ReservaCrearDTO;
import org.example.lab10_20223291.Dto.ReservaListaDTO;

import java.sql.*;
import java.util.ArrayList;

public class ReservaItemDAO extends DaoBase {

    public ArrayList<ReservaListaDTO> listarTodos() {
        ArrayList<ReservaListaDTO> lista = new ArrayList<>();
        String sql = "SELECT ri.id_item, e.titulo as titulo_evento, e.fecha as fecha_evento, " +
                     "u.nombres as nombres_usuario, u.apellidos as apellidos_usuario, u.email, " +
                     "tt.nombre as nombre_ticket, ri.cantidad as cantidad_reservas " +
                     "FROM reserva_item ri " +
                     "INNER JOIN usuario u ON ri.id_usuario = u.id_usuario " +
                     "INNER JOIN ticket_tipo tt ON ri.id_ticket_tipo = tt.id_ticket_tipo " +
                     "INNER JOIN evento e ON tt.id_evento = e.id_evento " +
                     "ORDER BY ri.agregado_en DESC";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                ReservaListaDTO dto = new ReservaListaDTO();
                dto.setIdItem(rs.getInt("id_item"));
                dto.setTituloEvento(rs.getString("titulo_evento"));
                dto.setFechaEvento(rs.getDate("fecha_evento"));
                dto.setNombresUsuario(rs.getString("nombres_usuario"));
                dto.setApellidosUsuario(rs.getString("apellidos_usuario"));
                dto.setEmail(rs.getString("email"));
                dto.setNombreTicket(rs.getString("nombre_ticket"));
                dto.setCantidadReservas(rs.getInt("cantidad_reservas"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void crear(ReservaCrearDTO reservaItem) throws SQLException {
        String sql = "INSERT INTO reserva_item (id_usuario, id_ticket_tipo, cantidad) VALUES (?, ?, ?)";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, reservaItem.getIdUsuario());
            pstmt.setInt(2, reservaItem.getIdTicketTipo());
            pstmt.setInt(3, reservaItem.getCantidad());
            pstmt.executeUpdate();
            actualizarCupoDisponible(conn, reservaItem.getIdTicketTipo(), reservaItem.getCantidad());
        }
    }

    private void actualizarCupoDisponible(Connection conn, int idTicketTipo, int cantidad) throws SQLException {
        String sql = "UPDATE ticket_tipo SET cupo_disponible = cupo_disponible - ? WHERE id_ticket_tipo = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, cantidad);
            pstmt.setInt(2, idTicketTipo);
            pstmt.executeUpdate();
        }
    }

    public void eliminar(int idItem) throws SQLException {
        String sql = "SELECT id_ticket_tipo, cantidad FROM reserva_item WHERE id_item = ?";

        try (Connection conn = this.getConnection()) {
            int idTicketTipo = 0;
            int cantidad = 0;

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, idItem);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        idTicketTipo = rs.getInt("id_ticket_tipo");
                        cantidad = rs.getInt("cantidad");
                    }
                }
            }
            String deleteSql = "DELETE FROM reserva_item WHERE id_item = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                pstmt.setInt(1, idItem);
                pstmt.executeUpdate();
            }
            if (idTicketTipo > 0) {
                String updateSql = "UPDATE ticket_tipo SET cupo_disponible = cupo_disponible + ? WHERE id_ticket_tipo = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                    pstmt.setInt(1, cantidad);
                    pstmt.setInt(2, idTicketTipo);
                    pstmt.executeUpdate();
                }
            }
        }
    }
}

