package gui;

import dao.DevolucaoDAO;
import modelo.Devolucao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Date;
import java.sql.SQLException;

public class TelaCadastroDevolucao extends JInternalFrame {
    private JTextField campoId, campoData, campoEmprestimo;

    public TelaCadastroDevolucao() {
        super("Cadastro de Devolução", true, true, true, true);
        setSize(350, 200);
        setLayout(new GridLayout(4, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Data (YYYY-MM-DD):")); campoData = new JTextField(); add(campoData);
        add(new JLabel("ID Empréstimo:")); campoEmprestimo = new JTextField(); add(campoEmprestimo);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarDevolucao);
        add(btnSalvar);
    }

    private void salvarDevolucao(ActionEvent e) {
        try {
            Devolucao dev = new Devolucao(
                Integer.parseInt(campoId.getText()),
                Date.valueOf(campoData.getText()),
                Integer.parseInt(campoEmprestimo.getText())
            );
            new DevolucaoDAO().inserir(dev);
            JOptionPane.showMessageDialog(this, "Devolução salva com sucesso!");
        } catch (SQLException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}