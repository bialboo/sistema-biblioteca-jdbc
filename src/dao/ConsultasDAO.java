package dao;

import conexao.Conexao;
import java.sql.*;

public class ConsultasDAO {

    public void livrosPorUsuario() {
        String sql = """
            SELECT u.nome AS usuario, COUNT(el.id_livro) AS total_livros_emprestados
            FROM usuario u
            JOIN emprestimo e ON u.id = e.id_usuario
            JOIN emprestimo_livro el ON e.id = el.id_emprestimo
            GROUP BY u.nome
            ORDER BY total_livros_emprestados DESC;
        """;
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("Usuário | Total de Livros Emprestados");
            while (rs.next()) {
                System.out.println(rs.getString("usuario") + " | " + rs.getInt("total_livros_emprestados"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void livrosEAutores() {
        String sql = """
            SELECT l.titulo, a.nome AS autor
            FROM livro l
            JOIN livro_autor la ON l.id = la.id_livro
            JOIN autor a ON la.id_autor = a.id
            ORDER BY l.titulo;
        """;
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("Livro | Autor");
            while (rs.next()) {
                System.out.println(rs.getString("titulo") + " | " + rs.getString("autor"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void emprestimosPorFuncionario() {
        String sql = """
            SELECT f.nome AS funcionario, COUNT(e.id) AS total_emprestimos
            FROM funcionario f
            LEFT JOIN emprestimo e ON f.id = e.id_funcionario
            GROUP BY f.nome
            ORDER BY total_emprestimos DESC;
        """;
        try (Connection conn = Conexao.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("Funcionário | Total de Empréstimos");
            while (rs.next()) {
                System.out.println(rs.getString("funcionario") + " | " + rs.getInt("total_emprestimos"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
