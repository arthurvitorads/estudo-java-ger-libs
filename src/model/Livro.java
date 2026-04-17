package model;

public class Livro {
    private String titulo;
    private String autor;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, int quantidadeDisponivel) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título do livro não pode ser vazio.");
        }
        if (quantidadeDisponivel < 0) {
            throw new IllegalArgumentException("Quantidade disponível não pode ser negativa.");
        }
        this.titulo = titulo.trim();
        this.autor = autor == null ? "Não informado" : autor.trim();
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void diminuirQuantidade() {
        if (quantidadeDisponivel <= 0) {
            throw new IllegalStateException("Não há exemplares disponíveis para empréstimo.");
        }
        quantidadeDisponivel--;
    }

    public void aumentarQuantidade() {
        quantidadeDisponivel++;
    }

    @Override
    public String toString() {
        return "Livro{titulo='" + titulo + "', autor='" + autor + "', quantidadeDisponivel=" + quantidadeDisponivel + "}";
    }
}
