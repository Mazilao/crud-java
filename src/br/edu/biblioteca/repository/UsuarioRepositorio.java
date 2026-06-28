package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Usuario;

import java.util.*;
import java.util.stream.Collectors;


public class UsuarioRepositorio implements Repositorio<Usuario, Integer> {

    private final Map<Integer, Usuario> armazenamento = new HashMap<>();
    private int proximoId = 1;

    @Override
    public void salvar(Usuario usuario) {
        usuario.setId(proximoId++);
        armazenamento.put(usuario.getId(), usuario);
    }

    @Override
    public Optional<Usuario> buscarPorId(Integer id) {
        return Optional.ofNullable(armazenamento.get(id));
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>(armazenamento.values());
    }

    @Override
    public void atualizar(Usuario usuario) {
        if (armazenamento.containsKey(usuario.getId())) {
            armazenamento.put(usuario.getId(), usuario);
        }
    }

    @Override
    public boolean deletar(Integer id) {
        return armazenamento.remove(id) != null;
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return armazenamento.values().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
