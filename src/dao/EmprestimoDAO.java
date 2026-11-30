package dao;

import conexao.Conexao;
import modelo.Emprestimo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAO {
    public void inserir(Emprestimo emprestimo) throws SQLException {
        String sql = "INSERT INTO emprestimo (id, data, id_usuario, id_funcionario) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, emprestimo.getId());
            stmt.setDate(2, emprestimo.getData());
            stmt.setInt(3, emprestimo.getIdUsuario());
            stmt.setInt(4, emprestimo.getIdFuncionario());
            stmt.executeUpdate();
        }
    }
    
    public void atualizar(Emprestimo emprestimo) throws SQLException {
        String sql = "UPDATE emprestimo SET data = ?, id_usuario = ?, id_funcionario = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, emprestimo.getData());
            stmt.setInt(2, emprestimo.getIdUsuario());
            stmt.setInt(3, emprestimo.getIdFuncionario());
            stmt.setInt(4, emprestimo.getId());
            stmt.executeUpdate();
        }
    }

    public void vincularLivro(int idEmprestimo, int idLivro) throws SQLException {
        String sql = "INSERT INTO emprestimo_livro (id_emprestimo, id_livro) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idEmprestimo);
            stmt.setInt(2, idLivro);
            stmt.executeUpdate();
        }
    }
    
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM emprestimo WHERE id = ?";
        try (Connection conn = Conexao.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            
        }
        new EmprestimoDAO().deletar(1);
    }

    public List<Emprestimo> listarTodos() throws SQLException {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimo";
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                emprestimos.add(new Emprestimo(
                    rs.getInt("id"),
                    rs.getDate("data"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_funcionario")
                ));
            }
        }
        return emprestimos;
    }
}