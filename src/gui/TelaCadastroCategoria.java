package gui;

import dao.CategoriaDAO;
import modelo.Categoria;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class TelaCadastroCategoria extends JInternalFrame {
    private JTextField campoId, campoNome;

    public TelaCadastroCategoria() {
        super("Cadastro de Categoria", true, true, true, true);
        setSize(300, 150);
        setLayout(new GridLayout(3, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Nome:")); campoNome = new JTextField(); add(campoNome);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarCategoria);
        add(btnSalvar);
    }

    private void salvarCategoria(ActionEvent e) {
        try {
            Categoria cat = new Categoria(
                Integer.parseInt(campoId.getText()),
                campoNome.getText()
            );
            new CategoriaDAO().inserir(cat);
            JOptionPane.showMessageDialog(this, "Categoria salva com sucesso!");
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}