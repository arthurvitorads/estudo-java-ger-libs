package view;

import controller.BibliotecaController;
import model.Aluno;
import model.Emprestimo;
import model.Livro;
import controller.MensageriaController;

import java.util.List;
public class Main {
    public static void main(String[] args) {
        BibliotecaController controller = new BibliotecaController();
        MensageriaController msg = new MensageriaController();

        msg.mostrarMensagem("=== Sistema de Controle de Biblioteca Escolar ===\n");

        msg.mostrarMensagem("Cadastro de livros:");
        Livro livro1 = controller.cadastrarLivro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 2);
        Livro livro2 = controller.cadastrarLivro("Dom Quixote", "Miguel de Cervantes", 1);
        msg.mostrarMensagem("Livro cadastrado: " + livro1);
        msg.mostrarMensagem("Livro cadastrado: " + livro2 + "\n");

        msg.mostrarMensagem("Cadastro de alunos:");
        Aluno aluno1 = controller.cadastrarAluno("Maria Silva", "2024001", "(11) 99999-0001");
        Aluno aluno2 = controller.cadastrarAluno("João Pereira", "2024002", "(11) 99999-0002");
        msg.mostrarMensagem("Aluno cadastrado: " + aluno1);
        msg.mostrarMensagem("Aluno cadastrado: " + aluno2 + "\n");

        msg.mostrarMensagem("Registro de empréstimos:");
        Emprestimo emprestimo1 = controller.registrarEmprestimo(aluno1, livro1);
        msg.mostrarMensagem("Empréstimo registrado: " + emprestimo1);

        Emprestimo emprestimo2 = controller.registrarEmprestimo(aluno2, livro2);
        msg.mostrarMensagem("Empréstimo registrado: " + emprestimo2 + "\n");

        msg.mostrarMensagem("Tentativa de emprestar sem estoque disponível:");
        try {
            controller.registrarEmprestimo(aluno2, livro2);
        } catch (IllegalStateException excecao) {
            msg.mostrarErro("Erro esperado: " + excecao.getMessage() + "\n");
        }

        msg.mostrarMensagem("Lista de livros emprestados atualmente:");
        List<Emprestimo> emprestimosAtivos = controller.listarLivrosEmprestados();
        msg.mostrarLivrosEmprestados(emprestimosAtivos);
        msg.mostrarMensagem("");

        msg.mostrarMensagem("Alunos com livros em aberto:");
        List<Aluno> alunosPendentes = controller.listarAlunosComPendencias();
        msg.mostrarAlunosPendentes(alunosPendentes);
        msg.mostrarMensagem("");

        msg.mostrarMensagem("Registrando devolução do primeiro empréstimo:");
        controller.registrarDevolucao(emprestimo1);
        msg.mostrarMensagem("Empréstimo devolvido: " + emprestimo1 + "\n");

        msg.mostrarMensagem("Tentativa de devolver o mesmo empréstimo duas vezes:");
        try {
            controller.registrarDevolucao(emprestimo1);
        } catch (IllegalStateException excecao) {
            msg.mostrarErro("Erro esperado: " + excecao.getMessage() + "\n");
        }

        msg.mostrarMensagem("Livros emprestados após devolução:");
        emprestimosAtivos = controller.listarLivrosEmprestados();
        msg.mostrarLivrosEmprestados(emprestimosAtivos);
        msg.mostrarMensagem("");

        msg.mostrarMensagem("Alunos com pendências após devolução:");
        alunosPendentes = controller.listarAlunosComPendencias();
        msg.mostrarAlunosPendentes(alunosPendentes);
        msg.mostrarMensagem("");

        msg.mostrarMensagem("Histórico completo de empréstimos:");
        msg.mostrarHistorico(controller.listarHistoricoEmprestimos());

        msg.mostrarMensagem("\n=== Fim da simulação ===");
    }
}
