package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Livro;

import java.util.*;
import java.util.stream.Collectors;

public class LivroRepositorio implements Repositorio<Livro, Integer> {

    private final Map<Integer, Livro> armazenamento = new HashMap<>();
    private int proximoId = 1;

    @Override
    public void salvar(Livro livro) {
        livro.setId(proximoId++);
        armazenamento.put(livro.getId(), livro);
    }

    @Override
    public Optional<Livro> buscarPorId(Integer id) {
        return Optional.ofNullable(armazenamento.get(id));
    }

    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(armazenamento.values());
    }

    @Override
    public void atualizar(Livro livro) {
        if (armazenamento.containsKey(livro.getId())) {
            armazenamento.put(livro.getId(), livro);
        }
    }

    @Override
    public boolean deletar(Integer id) {
        return armazenamento.remove(id) != null;
    }

    public List<Livro> buscarPorAutor(String autor) {
        return armazenamento.values().stream()
                .filter(l -> l.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Livro> listarDisponiveis() {
        return armazenamento.values().stream()
                .filter(Livro::isDisponivel)
                .collect(Collectors.toList());
    }
}
