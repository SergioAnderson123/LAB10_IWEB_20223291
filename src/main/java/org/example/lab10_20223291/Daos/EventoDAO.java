package org.example.lab10_20223291.Daos;

import org.example.lab10_20223291.Dto.EventoCrearDTO;
import org.example.lab10_20223291.Dto.EventoListaDTO;

import java.sql.*;
import java.util.ArrayList;

public class EventoDAO extends DaoBase {

    public ArrayList<EventoListaDTO> listarTodos() {
        ArrayList<EventoListaDTO> lista = new ArrayList<>();
        String sql = "SELECT id_evento, titulo, descripcion, fecha, lugar FROM evento ORDER BY fecha";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                EventoListaDTO dto = new EventoListaDTO();
                dto.setIdEvento(rs.getInt("id_evento"));
                dto.setTitulo(rs.getString("titulo"));
                dto.setDescripcion(rs.getString("descripcion"));
                dto.setFecha(rs.getDate("fecha"));
                dto.setLugar(rs.getString("lugar"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void crear(EventoCrearDTO evento) throws SQLException {
        String sql = "INSERT INTO evento (titulo, descripcion, fecha, lugar) VALUES (?, ?, ?, ?)";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, evento.getTitulo());
            pstmt.setString(2, evento.getDescripcion());
            pstmt.setDate(3, evento.getFecha());
            pstmt.setString(4, evento.getLugar());
            pstmt.executeUpdate();
        }
    }

    public void eliminar(int idEvento) throws SQLException {
        String sql = "DELETE FROM evento WHERE id_evento = ?";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idEvento);
            pstmt.executeUpdate();
        }
    }

    public EventoListaDTO obtenerPorId(int idEvento) throws SQLException {
        String sql = "SELECT id_evento, titulo, descripcion, fecha, lugar FROM evento WHERE id_evento = ?";
        EventoListaDTO evento = null;

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idEvento);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    evento = new EventoListaDTO();
                    evento.setIdEvento(rs.getInt("id_evento"));
                    evento.setTitulo(rs.getString("titulo"));
                    evento.setDescripcion(rs.getString("descripcion"));
                    evento.setFecha(rs.getDate("fecha"));
                    evento.setLugar(rs.getString("lugar"));
                }
            }
        }

        return evento;
    }
}

