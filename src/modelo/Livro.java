package modelo;

public class Livro {
    private int id;
    private String titulo;
    private int ano;
    private int idEditora;
    private int idCategoria;
    
    public Livro() {}
    public Livro(int id, String titulo, int ano, int idEditora, int idCategoria) {
        this.id = id;
        this.titulo = titulo;
        this.ano = ano;
        this.idEditora = idEditora;
        this.idCategoria = idCategoria;
    }
    
    public int getId() { 
    	return id; 
    }
    
    public void setId(int id) { 
    	this.id = id; 
    }
    
    public String getTitulo() { 
    	return titulo; 
    }
    
    public void setTitulo(String titulo) { 
    	this.titulo = titulo; 
    
    }
    public int getAno() { 
    	return ano; 
    
    }
    public void setAno(int ano) { 
    	this.ano = ano; 
    }
    
    public int getIdEditora() { 
    	return idEditora; 
    }
    
    public void setIdEditora(int idEditora) { 
    	this.idEditora = idEditora; 
    }
    
    public int getIdCategoria() { 
    	return idCategoria; 
    }
    
    public void setIdCategoria(int idCategoria) { 
    	this.idCategoria = idCategoria; 
    }
}