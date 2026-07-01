package model;

public class Livro {
    
    private String titulo;
    private String autor;
    private int paginas;
    private String status;
    private String caminhoCapa;
    private String prateleira; 

    public Livro(String titulo, String autor, int paginas, String status, String caminhoCapa, String prateleira) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.status = status;
        this.caminhoCapa = caminhoCapa;
        this.prateleira = prateleira;
    }

    public Livro(String titulo, String autor, int paginas, String status, String caminhoCapa) {
        this(titulo, autor, paginas, status, caminhoCapa, "Nenhuma");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCaminhoCapa() {
        return caminhoCapa;
    }

    public void setCaminhoCapa(String caminhoCapa) {
        this.caminhoCapa = caminhoCapa;
    }

    public String getPrateleira() {
        return prateleira;
    }

    public void setPrateleira(String prateleira) {
        this.prateleira = prateleira;
    }
}