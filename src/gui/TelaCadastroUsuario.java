package gui;

import dao.UsuarioDAO;
import modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class TelaCadastroUsuario extends JInternalFrame {
    private JTextField campoId, campoNome, campoTipo, campoEmail;

    public TelaCadastroUsuario() {
        super("Cadastro de Usuário", true, true, true, true);
        setSize(400, 250);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Nome:")); campoNome = new JTextField(); add(campoNome);
        add(new JLabel("Tipo:")); campoTipo = new JTextField(); add(campoTipo);
        add(new JLabel("Email:")); campoEmail = new JTextField(); add(campoEmail);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarUsuario);
        add(btnSalvar);
    }

    private void salvarUsuario(ActionEvent e) {
        try {
            Usuario u = new Usuario(
                Integer.parseInt(campoId.getText()),
                campoNome.getText(), campoTipo.getText(), campoEmail.getText()
            );
            new UsuarioDAO().inserir(u);
            JOptionPane.showMessageDialog(this, "Usuário salvo com sucesso!");
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}