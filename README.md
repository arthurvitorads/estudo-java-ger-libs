# Sistema de Controle de Biblioteca Escolar

Este projeto implementa um sistema de controle de biblioteca escolar em Java, seguindo os requisitos de orientação a objetos e regras de negócio.

## Classes Identificadas

- `Livro`
  - Representa um livro disponível na biblioteca.
  - Possui título, autor e quantidade disponível.
  - Valida título não vazio e quantidade não negativa.

- `Aluno`
  - Representa um aluno cadastrado na biblioteca.
  - Possui nome, matrícula e telefone.
  - Valida nome não vazio.

- `Emprestimo`
  - Representa um registro de empréstimo de livro.
  - Referencia um `Aluno` e um `Livro`.
  - Armazena data do empréstimo e status de devolução.
  - Permite registrar devolução apenas uma vez.

- `SistemaBiblioteca`
  - Gerencia listas de livros, alunos e empréstimos.
  - Implementa cadastro de livros e alunos.
  - Controla empréstimos e devoluções.
  - Permite consultar livros emprestados, alunos com pendências e histórico.

## Regras de Negócio

- `Livro` não pode ter título vazio.
- `Livro` não pode ter quantidade negativa.
- `Aluno` não pode ter nome vazio.
- Não é possível emprestar um livro quando o estoque está zerado.
- Ao emprestar, a quantidade disponível do livro diminui.
- Ao devolver, a quantidade disponível do livro aumenta.
- Não é permitido devolver o mesmo empréstimo duas vezes.
- O sistema permite consultar livros emprestados no momento.
- O sistema permite consultar alunos com livros em aberto.

## Como Executar

1. Navegue até a pasta `src`.
2. Compile os arquivos Java:

```bash
javac biblioteca\*.java
```

3. Execute a classe `Main`:

```bash
java Main
```

## Simulação na Classe Main

A classe `Main` realiza uma simulação com os seguintes passos:

- cadastro de livros;
- cadastro de alunos;
- realização de empréstimos;
- tentativa de empréstimo sem estoque disponível;
- registro de devolução;
- tentativa de devolução dupla (erro esperado);
- listagem de livros emprestados;
- listagem de alunos com pendências;
- exibição do histórico de empréstimos.
