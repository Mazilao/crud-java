package br.edu.biblioteca.model;


public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private Categoria categoria;
    private boolean disponivel;

    public Livro() {
        this.disponivel = true;
    }

    public Livro(int id, String titulo, String autor, String isbn,
                 int anoPublicacao, Categoria categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.categoria = categoria;
        this.disponivel = true;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s (%d) | %s | %s",
                id, titulo, autor, anoPublicacao,
                categoria != null ? categoria.getNome() : "Sem categoria",
                disponivel ? "Disponível" : "Emprestado");
    }
}
