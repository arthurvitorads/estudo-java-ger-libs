package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    private Aluno aluno;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private boolean devolvido;

    public Emprestimo(Aluno aluno, Livro livro, LocalDate dataEmprestimo) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (livro == null) {
            throw new IllegalArgumentException("Livro não pode ser nulo.");
        }
        if (dataEmprestimo == null) {
            throw new IllegalArgumentException("Data do empréstimo não pode ser nula.");
        }
        this.aluno = aluno;
        this.livro = livro;
        this.dataEmprestimo = dataEmprestimo;
        this.devolvido = false;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Livro getLivro() {
        return livro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void registrarDevolucao() {
        if (devolvido) {
            throw new IllegalStateException("Este empréstimo já foi devolvido.");
        }
        devolvido = true;
        livro.aumentarQuantidade();
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Emprestimo{aluno='" + aluno.getNome() + "', livro='" + livro.getTitulo() + "', data='" + dataEmprestimo.format(formato) + "', status='" + (devolvido ? "devolvido" : "emprestado") + "'}";
    }
}
