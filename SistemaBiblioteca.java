import java.util.ArrayList;

/**
 * Classe central do sistema. Concentra as listas de objetos e as
 * regras de negócio de cadastro, empréstimo, devolução e consultas.
 */
public class SistemaBiblioteca {

    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Bibliotecario> bibliotecarios;
    private ArrayList<Emprestimo> emprestimos;

    public SistemaBiblioteca() {
        this.livros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.bibliotecarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    // ---------- Cadastros ----------

    public void cadastrarLivro(String titulo, String autor, String isbn) {
        Livro livro = new Livro(titulo, autor, isbn);
        livros.add(livro);
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void cadastrarUsuario(String nome, String cpf, String telefone) {
        Usuario usuario = new Usuario(nome, cpf, telefone);
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso!");
    }

    public void cadastrarBibliotecario(String nome, String cpf, String matricula, double salario) {
        Bibliotecario bibliotecario = new Bibliotecario(nome, cpf, matricula, salario);
        bibliotecarios.add(bibliotecario);
        System.out.println("Bibliotecário cadastrado com sucesso!");
    }

    // ---------- Empréstimo / Devolução ----------

    public void realizarEmprestimo(String isbn, String cpfUsuario) {
        Livro livro = buscarLivroPorIsbn(isbn);
        Usuario usuario = buscarUsuarioPorCpf(cpfUsuario);

        if (livro == null) {
            System.out.println("Livro não encontrado.");
            return;
        }
        if (usuario == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }
        if (!livro.isDisponivel()) {
            System.out.println("Este livro já está emprestado.");
            return;
        }

        livro.setDisponivel(false);
        usuario.incrementarEmprestimos();
        Emprestimo emprestimo = new Emprestimo(livro, usuario);
        emprestimos.add(emprestimo);
        System.out.println("Empréstimo realizado com sucesso!");
    }

    public void realizarDevolucao(String isbn, String cpfUsuario) {
        for (Emprestimo emp : emprestimos) {
            if (!emp.isDevolvido()
                    && emp.getLivro().getIsbn().equalsIgnoreCase(isbn)
                    && emp.getUsuario().getCpf().equals(cpfUsuario)) {
                emp.registrarDevolucao();
                System.out.println("Devolução registrada com sucesso!");
                return;
            }
        }
        System.out.println("Não foi encontrado um empréstimo em aberto com esses dados.");
    }

    // ---------- Listagens ----------

    public void listarLivrosDisponiveis() {
        System.out.println("\n--- Livros disponíveis ---");
        boolean encontrou = false;
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(livro);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    public void listarLivrosEmprestados() {
        System.out.println("\n--- Livros emprestados ---");
        boolean encontrou = false;
        for (Livro livro : livros) {
            if (!livro.isDisponivel()) {
                System.out.println(livro);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum livro emprestado no momento.");
        }
    }

    public void listarUsuarios() {
        System.out.println("\n--- Usuários cadastrados ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        // Chamada polimórfica: cada Pessoa exibe seus dados de forma diferente
        for (Usuario usuario : usuarios) {
            usuario.exibirDados();
        }
    }

    public void listarBibliotecarios() {
        System.out.println("\n--- Bibliotecários cadastrados ---");
        if (bibliotecarios.isEmpty()) {
            System.out.println("Nenhum bibliotecário cadastrado.");
            return;
        }
        for (Bibliotecario b : bibliotecarios) {
            b.exibirDados();
        }
    }

    public void listarHistoricoEmprestimos() {
        System.out.println("\n--- Histórico de empréstimos ---");
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado ainda.");
            return;
        }
        for (Emprestimo emp : emprestimos) {
            System.out.println(emp);
        }
    }

    // ---------- Buscas auxiliares ----------

    private Livro buscarLivroPorIsbn(String isbn) {
        for (Livro livro : livros) {
            if (livro.getIsbn().equalsIgnoreCase(isbn)) {
                return livro;
            }
        }
        return null;
    }

    private Usuario buscarUsuarioPorCpf(String cpf) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }
        return null;
    }
}
