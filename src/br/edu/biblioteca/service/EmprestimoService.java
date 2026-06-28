package br.edu.biblioteca.service;

import br.edu.biblioteca.model.Emprestimo;
import br.edu.biblioteca.model.Livro;
import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.repository.EmprestimoRepositorio;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

public class EmprestimoService {

    private static final int DIAS_EMPRESTIMO = 14;

    private final EmprestimoRepositorio repositorio;
    private final LivroService livroService;
    private final UsuarioService usuarioService;

    public EmprestimoService(EmprestimoRepositorio repositorio,
                              LivroService livroService,
                              UsuarioService usuarioService) {
        this.repositorio = repositorio;
        this.livroService = livroService;
        this.usuarioService = usuarioService;
    }

    public Emprestimo realizarEmprestimo(int livroId, int usuarioId) {
        Livro livro = livroService.buscarPorId(livroId)
                .orElseThrow(() -> new NoSuchElementException("Livro nao encontrado."));
        Usuario usuario = usuarioService.buscarPorId(usuarioId)
                .orElseThrow(() -> new NoSuchElementException("Usuario nao encontrado."));

        if (!livro.isDisponivel()) {
            throw new IllegalStateException("Livro '" + livro.getTitulo() + "' nao esta disponivel.");
        }

        LocalDate hoje = LocalDate.now();
        Emprestimo emprestimo = new Emprestimo(0, usuario, livro,
                hoje, hoje.plusDays(DIAS_EMPRESTIMO));

        livro.setDisponivel(false);
        livroService.atualizar(livro);

        repositorio.salvar(emprestimo);
        usuario.adicionarEmprestimo(emprestimo);

        System.out.printf("Emprestimo realizado: '%s' para %s. Devolver ate: %s%n",
                livro.getTitulo(), usuario.getNome(),
                hoje.plusDays(DIAS_EMPRESTIMO));

        return emprestimo;
    }

    public void realizarDevolucao(int emprestimoId) {
        Emprestimo emprestimo = repositorio.buscarPorId(emprestimoId)
                .orElseThrow(() -> new NoSuchElementException("Emprestimo nao encontrado."));

        if (emprestimo.getStatus() != Emprestimo.Status.ATIVO) {
            throw new IllegalStateException("Emprestimo ja foi encerrado.");
        }

        emprestimo.devolver(LocalDate.now());
        repositorio.atualizar(emprestimo);

        System.out.printf("Devolucao registrada. Status: %s%n", emprestimo.getStatus());
    }

    public List<Emprestimo> listarTodos() {
        return repositorio.listarTodos();
    }

    public List<Emprestimo> listarAtivos() {
        return repositorio.listarAtivos();
    }

    public List<Emprestimo> buscarPorUsuario(int usuarioId) {
        return repositorio.buscarPorUsuario(usuarioId);
    }
}
