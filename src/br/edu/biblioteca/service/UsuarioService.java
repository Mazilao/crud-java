package br.edu.biblioteca.service;

import br.edu.biblioteca.model.Usuario;
import br.edu.biblioteca.repository.UsuarioRepositorio;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;


public class UsuarioService {

    private final UsuarioRepositorio repositorio;

    public UsuarioService(UsuarioRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public void cadastrar(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do usuario nao pode ser vazio.");
        }
        if (repositorio.buscarPorEmail(usuario.getEmail()).isPresent()) {
            throw new IllegalStateException("Ja existe um usuario com o e-mail: " + usuario.getEmail());
        }
        repositorio.salvar(usuario);
        System.out.println("Usuario cadastrado: " + usuario.getNome());
    }

    public Optional<Usuario> buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    public List<Usuario> listarTodos() {
        return repositorio.listarTodos();
    }

    public void atualizar(Usuario usuario) {
        repositorio.buscarPorId(usuario.getId())
                .orElseThrow(() -> new NoSuchElementException("Usuario " + usuario.getId() + " nao encontrado."));
        repositorio.atualizar(usuario);
    }

    public void remover(int id) {
        if (!repositorio.deletar(id)) {
            throw new NoSuchElementException("Usuario com ID " + id + " nao encontrado.");
        }
    }
}
