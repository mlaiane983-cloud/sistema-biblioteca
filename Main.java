import java.util.Scanner;

/**
 * Ponto de entrada do sistema. Exibe o menu no terminal e
 * direciona as ações para a classe SistemaBiblioteca.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaBiblioteca sistema = new SistemaBiblioteca();

        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = lerOpcao(scanner);

            switch (opcao) {
                case 1:
                    cadastrarLivro(scanner, sistema);
                    break;
                case 2:
                    cadastrarUsuario(scanner, sistema);
                    break;
                case 3:
                    cadastrarBibliotecario(scanner, sistema);
                    break;
                case 4:
                    realizarEmprestimo(scanner, sistema);
                    break;
                case 5:
                    realizarDevolucao(scanner, sistema);
                    break;
                case 6:
                    sistema.listarLivrosDisponiveis();
                    break;
                case 7:
                    sistema.listarLivrosEmprestados();
                    break;
                case 8:
                    sistema.listarUsuarios();
                    break;
                case 9:
                    sistema.listarBibliotecarios();
                    break;
                case 10:
                    sistema.listarHistoricoEmprestimos();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
        System.out.println("1  - Cadastrar livro");
        System.out.println("2  - Cadastrar usuário");
        System.out.println("3  - Cadastrar bibliotecário");
        System.out.println("4  - Realizar empréstimo");
        System.out.println("5  - Realizar devolução");
        System.out.println("6  - Listar livros disponíveis");
        System.out.println("7  - Listar livros emprestados");
        System.out.println("8  - Listar usuários");
        System.out.println("9  - Listar bibliotecários");
        System.out.println("10 - Listar histórico de empréstimos");
        System.out.println("0  - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao(Scanner scanner) {
        try {
            int opcao = Integer.parseInt(scanner.nextLine().trim());
            return opcao;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void cadastrarLivro(Scanner scanner, SistemaBiblioteca sistema) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        sistema.cadastrarLivro(titulo, autor, isbn);
    }

    private static void cadastrarUsuario(Scanner scanner, SistemaBiblioteca sistema) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        sistema.cadastrarUsuario(nome, cpf, telefone);
    }

    private static void cadastrarBibliotecario(Scanner scanner, SistemaBiblioteca sistema) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Salário: ");
        double salario;
        try {
            salario = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido, salário definido como 0.0");
            salario = 0.0;
        }
        sistema.cadastrarBibliotecario(nome, cpf, matricula, salario);
    }

    private static void realizarEmprestimo(Scanner scanner, SistemaBiblioteca sistema) {
        System.out.print("ISBN do livro: ");
        String isbn = scanner.nextLine();
        System.out.print("CPF do usuário: ");
        String cpf = scanner.nextLine();
        sistema.realizarEmprestimo(isbn, cpf);
    }

    private static void realizarDevolucao(Scanner scanner, SistemaBiblioteca sistema) {
        System.out.print("ISBN do livro: ");
        String isbn = scanner.nextLine();
        System.out.print("CPF do usuário: ");
        String cpf = scanner.nextLine();
        sistema.realizarDevolucao(isbn, cpf);
    }
}
