import gui.TelaPrincipal;
import dao.ConsultasDAO;

public class Main {
    public static void main(String[] args) {
    	javax.swing.SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));

        ConsultasDAO consultas = new ConsultasDAO();
        System.out.println("\nConsulta 1: Livros por usuário");
        consultas.livrosPorUsuario();

        System.out.println("\nConsulta 2: Livros e autores");
        consultas.livrosEAutores();

        System.out.println("\nConsulta 3: Empréstimos por funcionário");
        consultas.emprestimosPorFuncionario();
    }
}

