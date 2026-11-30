package gui;

import dao.LivroDAO;
import modelo.Livro;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class TelaCadastroLivro extends JInternalFrame {
    private JTextField campoId, campoTitulo, campoAno, campoEditora, campoCategoria, campoAutor;

    public TelaCadastroLivro() {
        super("Cadastro de Livro", true, true, true, true);
        setSize(400, 350);
        setLayout(new GridLayout(7, 2));

        add(new JLabel("ID:")); campoId = new JTextField(); add(campoId);
        add(new JLabel("Título:")); campoTitulo = new JTextField(); add(campoTitulo);
        add(new JLabel("Ano:")); campoAno = new JTextField(); add(campoAno);
        add(new JLabel("ID Editora:")); campoEditora = new JTextField(); add(campoEditora);
        add(new JLabel("ID Categoria:")); campoCategoria = new JTextField(); add(campoCategoria);
        add(new JLabel("ID Autor:")); campoAutor = new JTextField(); add(campoAutor);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(this::salvarLivro);
        add(btnSalvar);
    }

    private void salvarLivro(ActionEvent e) {
        try {
            int id = Integer.parseInt(campoId.getText());
            Livro livro = new Livro(
                id,
                campoTitulo.getText(),
                Integer.parseInt(campoAno.getText()),
                Integer.parseInt(campoEditora.getText()),
                Integer.parseInt(campoCategoria.getText())
            );
            new LivroDAO().inserir(livro);
            int idAutor = Integer.parseInt(campoAutor.getText());
            new LivroDAO().vincularAutor(id, idAutor);
            JOptionPane.showMessageDialog(this, "Livro e vínculo com autor salvos com sucesso!");
        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
