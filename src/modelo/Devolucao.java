package modelo;

import java.sql.Date;

public class Devolucao {
    private int id;
    private Date data;
    private int idEmprestimo;
    public Devolucao() {}
    public Devolucao(int id, Date data, int idEmprestimo) {
        this.id = id;
        this.data = data;
        this.idEmprestimo = idEmprestimo;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public Date getData() { return data; }
    public void setData(Date data) { this.data = data; }
    
    public int getIdEmprestimo() { return idEmprestimo; }
    public void setIdEmprestimo(int idEmprestimo) { this.idEmprestimo = idEmprestimo; }
}