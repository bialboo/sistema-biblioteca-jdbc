package gui;

import dao.EmprestimoDAO;
import modelo.Emprestimo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Date;
import java.sql.SQLException;

public class TelaCadastroEmprestimo extends JInternalFrame {
    private JTextField campoId, campoData, campoUsuario, campoFuncionario, campoLivro;

    public TelaCadastroEmprestimo() {
        super("Cadastro de Empréstimo", true, true, true, true);
        setSize(400, 300);
        setLayout(new GridLayout(6, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Data (YYYY-MM-DD):")); campoData = new JTextField(); add(campoData);
        add(new JLabel("ID Usuário:")); campoUsuario = new JTextField(); add(campoUsuario);
        add(new JLabel("ID Funcionário:")); campoFuncionario = new JTextField(); add(campoFuncionario);
        add(new JLabel("ID Livro:")); campoLivro = new JTextField(); add(campoLivro);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarEmprestimo);
        add(btnSalvar);
    }

    private void salvarEmprestimo(ActionEvent e) {
        try {
            int id = Integer.parseInt(campoId.getText());
            Emprestimo emp = new Emprestimo(
                id,
                Date.valueOf(campoData.getText()),
                Integer.parseInt(campoUsuario.getText()),
                Integer.parseInt(campoFuncionario.getText())
            );
            new EmprestimoDAO().inserir(emp);
            int idLivro = Integer.parseInt(campoLivro.getText());
            new EmprestimoDAO().vincularLivro(id, idLivro);
            JOptionPane.showMessageDialog(this, "Empréstimo e vínculo com livro salvos com sucesso!");
        } catch (SQLException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}