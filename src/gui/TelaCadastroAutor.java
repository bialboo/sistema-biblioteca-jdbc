package gui;

import dao.AutorDAO;
import modelo.Autor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class TelaCadastroAutor extends JInternalFrame {
    private JTextField campoId;
    private JTextField campoNome;

    public TelaCadastroAutor() {
        super("Cadastro de Autor", true, true, true, true);
        setSize(300, 200);
        setLayout(new GridLayout(3, 2));

        add(new JLabel("ID:"));
        campoId = new JTextField();
        add(campoId);

        add(new JLabel("Nome:"));
        campoNome = new JTextField();
        add(campoNome);

        JButton botaoSalvar = new JButton("Salvar");
        botaoSalvar.addActionListener(this::salvarAutor);
        add(botaoSalvar);
    }

    private void salvarAutor(ActionEvent e) {
        try {
            int id = Integer.parseInt(campoId.getText());
            String nome = campoNome.getText();
            Autor autor = new Autor(id, nome);
            new AutorDAO().inserir(autor);
            JOptionPane.showMessageDialog(this, "Autor salvo com sucesso!");
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar autor: " + ex.getMessage());
        }
    }
}