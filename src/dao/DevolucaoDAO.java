package dao;

import conexao.Conexao;
import modelo.Devolucao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DevolucaoDAO {
    public void inserir(Devolucao devolucao) throws SQLException {
        String sql = "INSERT INTO devolucao (id, data, id_emprestimo) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, devolucao.getId());
            stmt.setDate(2, devolucao.getData());
            stmt.setInt(3, devolucao.getIdEmprestimo());
            stmt.executeUpdate();
        }
    }
    
    public void atualizar(Devolucao devolucao) throws SQLException {
        String sql = "UPDATE devolucao SET data = ?, id_emprestimo = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, devolucao.getData());
            stmt.setInt(2, devolucao.getIdEmprestimo());
            stmt.setInt(3, devolucao.getId());
            stmt.executeUpdate();
        }
    }
    
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM devolucao WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }


    public List<Devolucao> listarTodos() throws SQLException {
        List<Devolucao> devolucoes = new ArrayList<>();
        String sql = "SELECT * FROM devolucao";
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                devolucoes.add(new Devolucao(
                    rs.getInt("id"),
                    rs.getDate("data"),
                    rs.getInt("id_emprestimo")
                ));
            }
        }
        return devolucoes;
    }
}
