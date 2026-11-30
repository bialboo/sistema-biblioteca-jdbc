package dao;

import conexao.Conexao;
import modelo.Editora;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EditoraDAO {
    public void inserir(Editora editora) throws SQLException {
        String sql = "INSERT INTO editora (id, nome) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, editora.getId());
            stmt.setString(2, editora.getNome());
            stmt.executeUpdate();
        }
    }

    public List<Editora> listarTodos() throws SQLException {
        List<Editora> editoras = new ArrayList<>();
        String sql = "SELECT * FROM editora";
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                editoras.add(new Editora(rs.getInt("id"), rs.getString("nome")));
            }
        }
        return editoras;
    }

    public void atualizar(Editora editora) throws SQLException {
        String sql = "UPDATE editora SET nome = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, editora.getNome());
            stmt.setInt(2, editora.getId());
            stmt.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM editora WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}

