package org.example.lab10_20223291.Daos;

import org.example.lab10_20223291.Dto.TicketDetalleDTO;
import org.example.lab10_20223291.Dto.TicketListaDTO;
import org.example.lab10_20223291.Dto.TicketTipoCrearDTO;
import org.example.lab10_20223291.Dto.TicketTipoOptionDTO;

import java.sql.*;
import java.util.ArrayList;

public class TicketTipoDAO extends DaoBase {

    public ArrayList<TicketListaDTO> listarTodos() {
        ArrayList<TicketListaDTO> lista = new ArrayList<>();
        String sql = "SELECT tt.id_ticket_tipo, e.titulo as titulo_evento, e.descripcion as descripcion_evento, " +
                     "e.fecha as fecha_evento, e.lugar as lugar_evento, tt.nombre as nombre_ticket, " +
                     "tt.precio, tt.cupo_disponible " +
                     "FROM ticket_tipo tt " +
                     "INNER JOIN evento e ON tt.id_evento = e.id_evento " +
                     "ORDER BY e.fecha, tt.nombre";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                TicketListaDTO dto = new TicketListaDTO();
                dto.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                dto.setTituloEvento(rs.getString("titulo_evento"));
                dto.setDescripcionEvento(rs.getString("descripcion_evento"));
                dto.setFechaEvento(rs.getDate("fecha_evento"));
                dto.setLugarEvento(rs.getString("lugar_evento"));
                dto.setNombreTicket(rs.getString("nombre_ticket"));
                dto.setPrecio(rs.getBigDecimal("precio"));
                dto.setCupoDisponible(rs.getInt("cupo_disponible"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void crear(TicketTipoCrearDTO ticketTipo) throws SQLException {
        String sql = "INSERT INTO ticket_tipo (id_evento, nombre, precio, cupo_total, cupo_disponible) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, ticketTipo.getIdEvento());
            pstmt.setString(2, ticketTipo.getNombre());
            pstmt.setBigDecimal(3, ticketTipo.getPrecio());
            pstmt.setInt(4, ticketTipo.getCupoTotal());
            pstmt.setInt(5, ticketTipo.getCupoDisponible());
            pstmt.executeUpdate();
        }
    }

    public void eliminar(int idTicketTipo) throws SQLException {
        String sql = "DELETE FROM ticket_tipo WHERE id_ticket_tipo = ?";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTicketTipo);
            pstmt.executeUpdate();
        }
    }

    public TicketDetalleDTO obtenerPorId(int idTicketTipo) throws SQLException {
        String sql = "SELECT id_ticket_tipo, id_evento, nombre, precio, cupo_total, cupo_disponible FROM ticket_tipo WHERE id_ticket_tipo = ?";
        TicketDetalleDTO ticketTipo = null;

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idTicketTipo);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    ticketTipo = new TicketDetalleDTO();
                    ticketTipo.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                    ticketTipo.setIdEvento(rs.getInt("id_evento"));
                    ticketTipo.setNombre(rs.getString("nombre"));
                    ticketTipo.setPrecio(rs.getBigDecimal("precio"));
                    ticketTipo.setCupoTotal(rs.getInt("cupo_total"));
                    ticketTipo.setCupoDisponible(rs.getInt("cupo_disponible"));
                }
            }
        }

        return ticketTipo;
    }

    public ArrayList<TicketTipoOptionDTO> listarPorEvento(int idEvento) {
        ArrayList<TicketTipoOptionDTO> lista = new ArrayList<>();
        String sql = "SELECT id_ticket_tipo, nombre, precio, cupo_disponible FROM ticket_tipo WHERE id_evento = ? ORDER BY nombre";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idEvento);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    TicketTipoOptionDTO dto = new TicketTipoOptionDTO();
                    dto.setIdTicketTipo(rs.getInt("id_ticket_tipo"));
                    dto.setNombre(rs.getString("nombre"));
                    dto.setPrecio(rs.getBigDecimal("precio"));
                    dto.setCupoDisponible(rs.getInt("cupo_disponible"));
                    lista.add(dto);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

