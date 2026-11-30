package gui;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {
    private JDesktopPane desktop;

    public TelaPrincipal() {
        setTitle("Sistema Biblioteca");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        desktop = new JDesktopPane();
        setContentPane(desktop);
        desktop.setLayout(null);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(3, 1, 10, 10));
        painelBotoes.setBounds(300, 200, 200, 150);

        JButton btnCadastro = new JButton("Cadastro");
        btnCadastro.addActionListener(e -> abrirSubmenuCadastro());
        painelBotoes.add(btnCadastro);

        JButton btnBiblioteca = new JButton("Biblioteca");
        btnBiblioteca.addActionListener(e -> abrirSubmenuBiblioteca());
        painelBotoes.add(btnBiblioteca);

        JButton btnNegociacao = new JButton("Negociação");
        btnNegociacao.addActionListener(e -> abrirSubmenuNegociacao());
        painelBotoes.add(btnNegociacao);

        desktop.add(painelBotoes);
        setVisible(true);
    }

    private void abrirSubmenuCadastro() {
        JPopupMenu menu = new JPopupMenu();
        JMenuItem itemFuncionario = new JMenuItem("Funcionário");
        itemFuncionario.addActionListener(e -> abrirJanela(new TelaCadastroFuncionario()));
        menu.add(itemFuncionario);

        JMenuItem itemUsuario = new JMenuItem("Usuário");
        itemUsuario.addActionListener(e -> abrirJanela(new TelaCadastroUsuario()));
        menu.add(itemUsuario);

        menu.show(this, getWidth() / 2, getHeight() / 2);
    }

    private void abrirSubmenuBiblioteca() {
        JPopupMenu menu = new JPopupMenu();
        JMenuItem itemAutor = new JMenuItem("Autor");
        itemAutor.addActionListener(e -> abrirJanela(new TelaCadastroAutor()));
        menu.add(itemAutor);

        JMenuItem itemEditora = new JMenuItem("Editora");
        itemEditora.addActionListener(e -> abrirJanela(new TelaCadastroEditora()));
        menu.add(itemEditora);

        JMenuItem itemCategoria = new JMenuItem("Categoria");
        itemCategoria.addActionListener(e -> abrirJanela(new TelaCadastroCategoria()));
        menu.add(itemCategoria);

        JMenuItem itemLivro = new JMenuItem("Livro");
        itemLivro.addActionListener(e -> abrirJanela(new TelaCadastroLivro()));
        menu.add(itemLivro);

        menu.show(this, getWidth() / 2, getHeight() / 2);
    }

    private void abrirSubmenuNegociacao() {
        JPopupMenu menu = new JPopupMenu();
        JMenuItem itemEmprestimo = new JMenuItem("Empréstimo");
        itemEmprestimo.addActionListener(e -> abrirJanela(new TelaCadastroEmprestimo()));
        menu.add(itemEmprestimo);

        JMenuItem itemDevolucao = new JMenuItem("Devolução");
        itemDevolucao.addActionListener(e -> abrirJanela(new TelaCadastroDevolucao()));
        menu.add(itemDevolucao);

        JMenuItem itemConsultas = new JMenuItem("Consultas");
        itemConsultas.addActionListener(e -> abrirJanela(new TelaConsultas()));
        menu.add(itemConsultas);

        menu.show(this, getWidth() / 2, getHeight() / 2);
    }

    private void abrirJanela(JInternalFrame frame) {
        desktop.add(frame);
        frame.setVisible(true);
    }
}