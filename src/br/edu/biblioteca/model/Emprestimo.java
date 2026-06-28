package br.edu.biblioteca.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {

    public enum Status {
        ATIVO, DEVOLVIDO, ATRASADO
    }

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private Status status;

    public Emprestimo() {}

    public Emprestimo(int id, Usuario usuario, Livro livro,
                      LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.status = Status.ATIVO;
    }

    public void devolver(LocalDate dataReal) {
        this.dataDevolucaoReal = dataReal;
        this.status = dataReal.isAfter(dataDevolucaoPrevista) ? Status.ATRASADO : Status.DEVOLVIDO;
        this.livro.setDisponivel(true);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Livro getLivro() { return livro; }
    public void setLivro(Livro livro) { this.livro = livro; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate d) { this.dataEmprestimo = d; }

    public LocalDate getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDate d) { this.dataDevolucaoPrevista = d; }

    public LocalDate getDataDevolucaoReal() { return dataDevolucaoReal; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("[%d] Livro: '%s' | Usuario: %s | Emprestado: %s | Previsto: %s | Status: %s",
                id,
                livro != null ? livro.getTitulo() : "?",
                usuario != null ? usuario.getNome() : "?",
                dataEmprestimo != null ? dataEmprestimo.format(FMT) : "-",
                dataDevolucaoPrevista != null ? dataDevolucaoPrevista.format(FMT) : "-",
                status);
    }
}
