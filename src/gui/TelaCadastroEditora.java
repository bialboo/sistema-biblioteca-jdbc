package gui;

import dao.EditoraDAO;
import modelo.Editora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class TelaCadastroEditora extends JInternalFrame {
    private JTextField campoId, campoNome;

    public TelaCadastroEditora() {
        super("Cadastro de Editora", true, true, true, true);
        setSize(300, 150);
        setLayout(new GridLayout(3, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Nome:")); campoNome = new JTextField(); add(campoNome);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarEditora);
        add(btnSalvar);
    }

    private void salvarEditora(ActionEvent e) {
        try {
            Editora editora = new Editora(
                Integer.parseInt(campoId.getText()),
                campoNome.getText()
            );
            new EditoraDAO().inserir(editora);
            JOptionPane.showMessageDialog(this, "Editora salva com sucesso!");
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}

