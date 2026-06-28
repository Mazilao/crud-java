package br.edu.biblioteca.model;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private int id;
    private String nome;
    private String email;
    private String telefone;
    private List<Emprestimo> historico;

    public Usuario() {
        this.historico = new ArrayList<>();
    }

    public Usuario(int id, String nome, String email, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.historico = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public List<Emprestimo> getHistorico() { return historico; }
    public void adicionarEmprestimo(Emprestimo e) { this.historico.add(e); }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | %s", id, nome, email, telefone);
    }
}
