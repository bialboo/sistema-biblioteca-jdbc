package gui;

import dao.FuncionarioDAO;
import modelo.Funcionario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class TelaCadastroFuncionario extends JInternalFrame {
    private JTextField campoId, campoNome;

    public TelaCadastroFuncionario() {
        super("Cadastro de Funcionário", true, true, true, true);
        setSize(300, 150);
        setLayout(new GridLayout(3, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Nome:")); campoNome = new JTextField(); add(campoNome);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarFuncionario);
        add(btnSalvar);
    }

    private void salvarFuncionario(ActionEvent e) {
        try {
            Funcionario f = new Funcionario(
                Integer.parseInt(campoId.getText()),
                campoNome.getText()
            );
            new FuncionarioDAO().inserir(f);
            JOptionPane.showMessageDialog(this, "Funcionário salvo com sucesso!");
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
