package biblioteca;

import java.util.ArrayList;

public class Emprestimo {
    private String usuario;
    private String livro;
    private String dataemp;
    private String datadev;

    public ArrayList<Emprestimo> efetuaremprestimo(String livro, String usuario, String data, ArrayList<Emprestimo> lista){
        Emprestimo emp = new Emprestimo(); //Instanciamento
        emp.livro = livro;
        emp.usuario = usuario;
        emp.dataemp = data;
        lista.add(emp);
        return lista;
    }
    
    public ArrayList<Emprestimo> devolverlivro(String livro, String usuario, String dataemp, String datadev, ArrayList<Emprestimo> lista){
        
        return lista;
    }
    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getLivro() {
        return livro;
    }

    public void setLivro(String livro) {
        this.livro = livro;
    }

    public String getDataemp() {
        return dataemp;
    }

    public void setDataemp(String dataemp) {
        this.dataemp = dataemp;
    }

    public String getDatadev() {
        return datadev;
    }

    public void setDatadev(String datadev) {
        this.datadev = datadev;
    }
    
}
