package modelo;

import java.sql.Date;

public class Emprestimo {
    private int id;
    private Date data;
    private int idUsuario;
    private int idFuncionario;

    public Emprestimo() {}

    public Emprestimo(int id, Date data, int idUsuario, int idFuncionario) {
        this.id = id;
        this.data = data;
        this.idUsuario = idUsuario;
        this.idFuncionario = idFuncionario;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }
}

