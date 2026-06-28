package br.edu.biblioteca.repository;

import br.edu.biblioteca.model.Emprestimo;

import java.util.*;
import java.util.stream.Collectors;

public class EmprestimoRepositorio implements Repositorio<Emprestimo, Integer> {

    private final Map<Integer, Emprestimo> armazenamento = new HashMap<>();
    private int proximoId = 1;

    @Override
    public void salvar(Emprestimo emprestimo) {
        emprestimo.setId(proximoId++);
        armazenamento.put(emprestimo.getId(), emprestimo);
    }

    @Override
    public Optional<Emprestimo> buscarPorId(Integer id) {
        return Optional.ofNullable(armazenamento.get(id));
    }

    @Override
    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(armazenamento.values());
    }

    @Override
    public void atualizar(Emprestimo emprestimo) {
        if (armazenamento.containsKey(emprestimo.getId())) {
            armazenamento.put(emprestimo.getId(), emprestimo);
        }
    }

    @Override
    public boolean deletar(Integer id) {
        return armazenamento.remove(id) != null;
    }

    public List<Emprestimo> buscarPorUsuario(int usuarioId) {
        return armazenamento.values().stream()
                .filter(e -> e.getUsuario().getId() == usuarioId)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> listarAtivos() {
        return armazenamento.values().stream()
                .filter(e -> e.getStatus() == Emprestimo.Status.ATIVO)
                .collect(Collectors.toList());
    }
}
