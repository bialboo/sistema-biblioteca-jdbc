package gui;

import dao.ConsultasDAO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TelaConsultas extends JInternalFrame {
    public TelaConsultas() {
        super("Consultas SQL", true, true, true, true);
        setSize(300, 200);
        setLayout(new GridLayout(4, 1));

        JButton btn1 = new JButton("Livros por Usuário");
        btn1.addActionListener(this::consulta1);
        add(btn1);

        JButton btn2 = new JButton("Livros e Autores");
        btn2.addActionListener(this::consulta2);
        add(btn2);

        JButton btn3 = new JButton("Empréstimos por Funcionário");
        btn3.addActionListener(this::consulta3);
        add(btn3);

        JLabel info = new JLabel("Resultado será exibido no console.");
        info.setHorizontalAlignment(SwingConstants.CENTER);
        add(info);
    }

    private void consulta1(ActionEvent e) {
        new ConsultasDAO().livrosPorUsuario();
    }

    private void consulta2(ActionEvent e) {
        new ConsultasDAO().livrosEAutores();
    }

    private void consulta3(ActionEvent e) {
        new ConsultasDAO().emprestimosPorFuncionario();
    }
}
