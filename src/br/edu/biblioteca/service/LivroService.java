package br.edu.biblioteca.service;

import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.repository.LivroRepositorio;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;


public class LivroService {

    private final LivroRepositorio repositorio;

    public LivroService(LivroRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrar(Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank()) {
            throw new IllegalArgumentException("Titulo do livro nao pode ser vazio.");
        }
        if (livro.getIsbn() == null || livro.getIsbn().isBlank()) {
            throw new IllegalArgumentException("ISBN nao pode ser vazio.");
        }
        repositorio.salvar(livro);
        System.out.println("Livro cadastrado com sucesso: " + livro.getTitulo());
    }

    public Optional<Livro> buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    public List<Livro> listarTodos() {
        return repositorio.listarTodos();
    }

    public List<Livro> listarDisponiveis() {
        return repositorio.listarDisponiveis();
    }

    public List<Livro> buscarPorAutor(String autor) {
        return repositorio.buscarPorAutor(autor);
    }

    public void atualizar(Livro livro) {
        repositorio.buscarPorId(livro.getId())
                .orElseThrow(() -> new NoSuchElementException("Livro com ID " + livro.getId() + " nao encontrado."));
        repositorio.atualizar(livro);
        System.out.println("Livro atualizado: " + livro.getTitulo());
    }

    public void remover(int id) {
        if (!repositorio.deletar(id)) {
            throw new NoSuchElementException("Livro com ID " + id + " nao encontrado.");
        }
        System.out.println("Livro removido com sucesso.");
    }
}
