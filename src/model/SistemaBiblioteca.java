package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SistemaBiblioteca {
    private List<Livro> livros;
    private List<Aluno> alunos;
    private List<Emprestimo> emprestimos;

    public SistemaBiblioteca() {
        livros = new ArrayList<>();
        alunos = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public Livro cadastrarLivro(String titulo, String autor, int quantidadeDisponivel) {
        Livro livro = new Livro(titulo, autor, quantidadeDisponivel);
        livros.add(livro);
        return livro;
    }

    public Aluno cadastrarAluno(String nome, String matricula, String telefone) {
        Aluno aluno = new Aluno(nome, matricula, telefone);
        alunos.add(aluno);
        return aluno;
    }

    public Emprestimo registrarEmprestimo(Aluno aluno, Livro livro) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno inválido para empréstimo.");
        }
        if (livro == null) {
            throw new IllegalArgumentException("Livro inválido para empréstimo.");
        }
        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new IllegalStateException("Não é possível emprestar. Estoque do livro está zerado.");
        }
        livro.diminuirQuantidade();
        Emprestimo emprestimo = new Emprestimo(aluno, livro, LocalDate.now());
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void registrarDevolucao(Emprestimo emprestimo) {
        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo inválido para devolução.");
        }
        emprestimo.registrarDevolucao();
    }

    public List<Emprestimo> listarLivrosEmprestados() {
        List<Emprestimo> resultado = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido()) {
                resultado.add(emprestimo);
            }
        }
        return resultado;
    }

    public List<Aluno> listarAlunosComPendencias() {
        Set<Aluno> alunosPendentes = new HashSet<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido()) {
                alunosPendentes.add(emprestimo.getAluno());
            }
        }
        return new ArrayList<>(alunosPendentes);
    }

    public List<Emprestimo> listarHistoricoEmprestimos() {
        return new ArrayList<>(emprestimos);
    }
}
