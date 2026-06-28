package br.edu.biblioteca.ui;

import br.edu.biblioteca.model.*;
import br.edu.biblioteca.repository.*;
import br.edu.biblioteca.service.*;

import java.util.List;


public class Main {

    public static void main(String[] args) {


        LivroRepositorio livroRepo       = new LivroRepositorio();
        UsuarioRepositorio usuarioRepo   = new UsuarioRepositorio();
        EmprestimoRepositorio empRepo    = new EmprestimoRepositorio();

        LivroService livroService        = new LivroService(livroRepo);
        UsuarioService usuarioService    = new UsuarioService(usuarioRepo);
        EmprestimoService empService     = new EmprestimoService(empRepo, livroService, usuarioService);


        Categoria ficCientifica = new Categoria(1, "Ficcao Cientifica", "Literatura especulativa futurista");
        Categoria engSoftware   = new Categoria(2, "Engenharia de Software", "Livros tecnicos de desenvolvimento");


        separador("CADASTRO DE LIVROS");

        Livro l1 = new Livro(0, "Clean Code", "Robert C. Martin", "978-0132350884", 2008, engSoftware);
        Livro l2 = new Livro(0, "Domain-Driven Design", "Eric Evans", "978-0321125217", 2003, engSoftware);
        Livro l3 = new Livro(0, "Fundacao", "Isaac Asimov", "978-0553293357", 1951, ficCientifica);

        livroService.cadastrar(l1);
        livroService.cadastrar(l2);
        livroService.cadastrar(l3);

        separador("LISTAGEM DE LIVROS");
        livroService.listarTodos().forEach(System.out::println);

        separador("ATUALIZACAO DE LIVRO");
        l1.setTitulo("Clean Code: A Handbook of Agile Software Craftsmanship");
        livroService.atualizar(l1);
        livroService.buscarPorId(l1.getId()).ifPresent(System.out::println);

        separador("CADASTRO DE USUARIOS");

        Usuario u1 = new Usuario(0, "Ana Silva", "ana@email.com", "(32) 99001-1111");
        Usuario u2 = new Usuario(0, "Bruno Costa", "bruno@email.com", "(32) 99002-2222");

        usuarioService.cadastrar(u1);
        usuarioService.cadastrar(u2);

        separador("LISTAGEM DE USUARIOS");
        usuarioService.listarTodos().forEach(System.out::println);

        separador("REALIZANDO EMPRESTIMOS");
        Emprestimo e1 = empService.realizarEmprestimo(l1.getId(), u1.getId());
        Emprestimo e2 = empService.realizarEmprestimo(l3.getId(), u2.getId());

        separador("EMPRESTIMOS ATIVOS");
        empService.listarAtivos().forEach(System.out::println);

        separador("LIVROS DISPONIVEIS APOS EMPRESTIMOS");
        livroService.listarDisponiveis().forEach(System.out::println);

        separador("DEVOLUCAO");
        empService.realizarDevolucao(e1.getId());

        separador("STATUS FINAL DOS EMPRESTIMOS");
        empService.listarTodos().forEach(System.out::println);

        separador("REMOCAO DE LIVRO");
        livroService.remover(l2.getId());
        System.out.println("Total de livros apos remocao: " + livroService.listarTodos().size());
    }

    private static void separador(String titulo) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(55));
    }
}
