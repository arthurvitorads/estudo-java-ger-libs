package controller;

import model.Aluno;
import model.Emprestimo;

import java.util.List;

public class MensageriaController {
    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarErro(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarLivrosEmprestados(List<Emprestimo> emprestimos) {
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println("- " + emprestimo);
        }
    }

    public void mostrarAlunosPendentes(List<Aluno> alunos) {
        for (Aluno aluno : alunos) {
            System.out.println("- " + aluno.getNome() + " (matrícula: " + aluno.getMatricula() + ")");
        }
    }

    public void mostrarHistorico(List<Emprestimo> emprestimos) {
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println("- " + emprestimo);
        }
    }
}
