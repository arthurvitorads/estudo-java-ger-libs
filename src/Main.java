import java.util.List;

public class Main {
    public static void main(String[] args) {
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        System.out.println("=== Sistema de Controle de Biblioteca Escolar ===\n");

        System.out.println("Cadastro de livros:");
        Livro livro1 = sistema.cadastrarLivro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 2);
        Livro livro2 = sistema.cadastrarLivro("Dom Quixote", "Miguel de Cervantes", 1);
        System.out.println("Livro cadastrado: " + livro1);
        System.out.println("Livro cadastrado: " + livro2 + "\n");

        System.out.println("Cadastro de alunos:");
        Aluno aluno1 = sistema.cadastrarAluno("Maria Silva", "2024001", "(11) 99999-0001");
        Aluno aluno2 = sistema.cadastrarAluno("João Pereira", "2024002", "(11) 99999-0002");
        System.out.println("Aluno cadastrado: " + aluno1);
        System.out.println("Aluno cadastrado: " + aluno2 + "\n");

        System.out.println("Registro de empréstimos:");
        Emprestimo emprestimo1 = sistema.registrarEmprestimo(aluno1, livro1);
        System.out.println("Empréstimo registrado: " + emprestimo1);

        Emprestimo emprestimo2 = sistema.registrarEmprestimo(aluno2, livro2);
        System.out.println("Empréstimo registrado: " + emprestimo2 + "\n");

        System.out.println("Tentativa de emprestar sem estoque disponível:");
        try {
            sistema.registrarEmprestimo(aluno2, livro2);
        } catch (IllegalStateException excecao) {
            System.out.println("Erro esperado: " + excecao.getMessage() + "\n");
        }

        System.out.println("Lista de livros emprestados atualmente:");
        List<Emprestimo> emprestimosAtivos = sistema.listarLivrosEmprestados();
        for (Emprestimo emprestimo : emprestimosAtivos) {
            System.out.println("- " + emprestimo);
        }
        System.out.println();

        System.out.println("Alunos com livros em aberto:");
        List<Aluno> alunosPendentes = sistema.listarAlunosComPendencias();
        for (Aluno aluno : alunosPendentes) {
            System.out.println("- " + aluno.getNome() + " (matrícula: " + aluno.getMatricula() + ")");
        }
        System.out.println();

        System.out.println("Registrando devolução do primeiro empréstimo:");
        sistema.registrarDevolucao(emprestimo1);
        System.out.println("Empréstimo devolvido: " + emprestimo1 + "\n");

        System.out.println("Tentativa de devolver o mesmo empréstimo duas vezes:");
        try {
            sistema.registrarDevolucao(emprestimo1);
        } catch (IllegalStateException excecao) {
            System.out.println("Erro esperado: " + excecao.getMessage() + "\n");
        }

        System.out.println("Livros emprestados após devolução:");
        emprestimosAtivos = sistema.listarLivrosEmprestados();
        for (Emprestimo emprestimo : emprestimosAtivos) {
            System.out.println("- " + emprestimo);
        }
        System.out.println();

        System.out.println("Alunos com pendências após devolução:");
        alunosPendentes = sistema.listarAlunosComPendencias();
        for (Aluno aluno : alunosPendentes) {
            System.out.println("- " + aluno.getNome() + " (matrícula: " + aluno.getMatricula() + ")");
        }
        System.out.println();

        System.out.println("Histórico completo de empréstimos:");
        for (Emprestimo emprestimo : sistema.listarHistoricoEmprestimos()) {
            System.out.println("- " + emprestimo);
        }

        System.out.println("\n=== Fim da simulação ===");
    }
}
