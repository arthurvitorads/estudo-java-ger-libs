package model;

public class Aluno {
    private String nome;
    private String matricula;
    private String telefone;

    public Aluno(String nome, String matricula, String telefone) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do aluno não pode ser vazio.");
        }
        this.nome = nome.trim();
        this.matricula = matricula == null || matricula.trim().isEmpty() ? "Não informada" : matricula.trim();
        this.telefone = telefone == null || telefone.trim().isEmpty() ? "Não informado" : telefone.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTelefone() {
        return telefone;
    }

    @Override
    public String toString() {
        return "Aluno{nome='" + nome + "', matricula='" + matricula + "', telefone='" + telefone + "'}";
    }
}
