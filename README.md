# Sistema de Biblioteca — Projeto Integrador (POO)

Sistema em Java para controle de livros, usuários e empréstimos de uma biblioteca,
desenvolvido para o Projeto Integrador Final de Programação Orientada a Objetos.

## Como executar

### Pré-requisitos
- JDK (Java Development Kit) instalado, versão 11 ou superior.

### Passo a passo

1. Abra o terminal na pasta `src`:
   ```
   cd biblioteca/src
   ```

2. Compile todos os arquivos `.java`:
   ```
   javac *.java
   ```

3. Execute o programa:
   ```
   java Main
   ```

4. Use o menu numérico exibido no terminal para navegar entre as funcionalidades.

## Funcionalidades disponíveis

1. Cadastrar livro
2. Cadastrar usuário
3. Cadastrar bibliotecário
4. Realizar empréstimo
5. Realizar devolução
6. Listar livros disponíveis
7. Listar livros emprestados
8. Listar usuários (com dados exibidos de forma polimórfica)
9. Listar bibliotecários
10. Listar histórico de empréstimos
0. Sair

## Estrutura do projeto

```
src/
├── Main.java              -> menu e interação com o usuário
├── Pessoa.java             -> superclasse (nome, cpf)
├── Usuario.java            -> herda de Pessoa
├── Bibliotecario.java       -> herda de Pessoa
├── Livro.java              -> dados do acervo
├── Emprestimo.java          -> vínculo entre Livro e Usuario
└── SistemaBiblioteca.java  -> listas e regras de negócio
```

## Conceitos de POO aplicados

- **Classes e objetos**: 7 classes próprias (Pessoa, Usuario, Bibliotecario, Livro,
  Emprestimo, SistemaBiblioteca, Main).
- **Encapsulamento**: todos os atributos são `private`, com getters/setters públicos.
- **Construtores**: cada classe principal possui construtor próprio.
- **Herança**: `Usuario` e `Bibliotecario` herdam de `Pessoa`.
- **Polimorfismo**: o método `exibirDados()` é sobrescrito (`@Override`) em `Usuario`
  e `Bibliotecario`, cada um exibindo as informações de forma diferente.
- **Listas de objetos**: `ArrayList<Livro>`, `ArrayList<Usuario>`,
  `ArrayList<Bibliotecario>` e `ArrayList<Emprestimo>` armazenam os dados em memória.
- **Menu de interação**: implementado em `Main.java`, via `Scanner`.

## Observações

- Os dados são armazenados apenas em memória (sem banco de dados), conforme
  permitido pelas regras do projeto — ao fechar o programa, os cadastros são perdidos.
- Um livro só pode ser emprestado se estiver disponível; ao devolver, ele volta
  automaticamente para a lista de disponíveis.
- A busca de livro e usuário é feita por ISBN e CPF, respectivamente.
