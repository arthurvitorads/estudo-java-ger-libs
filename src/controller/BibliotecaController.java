package controller;

import model.Aluno;
import model.Emprestimo;
import model.Livro;
import model.SistemaBiblioteca;

import java.util.List;

public class BibliotecaController {
    private SistemaBiblioteca sistema;

    public BibliotecaController() {
        sistema = new SistemaBiblioteca();
    }

    public Livro cadastrarLivro(String titulo, String autor, int quantidadeDisponivel) {
        return sistema.cadastrarLivro(titulo, autor, quantidadeDisponivel);
    }

    public Aluno cadastrarAluno(String nome, String matricula, String telefone) {
        return sistema.cadastrarAluno(nome, matricula, telefone);
    }

    public Emprestimo registrarEmprestimo(Aluno aluno, Livro livro) {
        return sistema.registrarEmprestimo(aluno, livro);
    }

    public void registrarDevolucao(Emprestimo emprestimo) {
        sistema.registrarDevolucao(emprestimo);
    }

    public List<Emprestimo> listarLivrosEmprestados() {
        return sistema.listarLivrosEmprestados();
    }

    public List<Aluno> listarAlunosComPendencias() {
        return sistema.listarAlunosComPendencias();
    }

    public List<Emprestimo> listarHistoricoEmprestimos() {
        return sistema.listarHistoricoEmprestimos();
    }
}
