package org.example.lab10_20223291.Daos;

import org.example.lab10_20223291.Dto.UsuarioListaDTO;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDAO extends DaoBase {

    public ArrayList<UsuarioListaDTO> listarTodos() {
        ArrayList<UsuarioListaDTO> lista = new ArrayList<>();
        String sql = "SELECT id_usuario, nombres, apellidos, email FROM usuario ORDER BY apellidos, nombres";

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                UsuarioListaDTO dto = new UsuarioListaDTO();
                dto.setIdUsuario(rs.getInt("id_usuario"));
                dto.setNombres(rs.getString("nombres"));
                dto.setApellidos(rs.getString("apellidos"));
                dto.setEmail(rs.getString("email"));
                lista.add(dto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public UsuarioListaDTO obtenerPorId(int idUsuario) throws SQLException {
        String sql = "SELECT id_usuario, nombres, apellidos, email FROM usuario WHERE id_usuario = ?";
        UsuarioListaDTO usuario = null;

        try (Connection conn = this.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idUsuario);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new UsuarioListaDTO();
                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombres(rs.getString("nombres"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setEmail(rs.getString("email"));
                }
            }
        }

        return usuario;
    }
}

