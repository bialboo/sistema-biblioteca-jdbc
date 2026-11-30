package dao;

import modelo.Autor;
import conexao.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO {
    public void inserir(Autor autor) throws SQLException {
        String sql = "INSERT INTO autor (id, nome) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, autor.getId());
            stmt.setString(2, autor.getNome());
            stmt.executeUpdate();
        }
    }
    
    public void atualizar(Autor autor) throws SQLException {
        String sql = "UPDATE autor SET nome = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, autor.getNome());
            stmt.setInt(2, autor.getId());
            stmt.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM autor WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }


    public List<Autor> listarTodos() throws SQLException {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autor";
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                autores.add(new Autor(rs.getInt("id"), rs.getString("nome")));
            }
        }
        return autores;
    }
}
