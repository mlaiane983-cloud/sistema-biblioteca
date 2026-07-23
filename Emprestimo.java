import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Representa o empréstimo de um livro para um usuário.
 */
public class Emprestimo {

    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean devolvido;

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = null;
        this.devolvido = false;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void registrarDevolucao() {
        this.dataDevolucao = LocalDate.now();
        this.devolvido = true;
        this.livro.setDisponivel(true);
    }

    @Override
    public String toString() {
        String devolucaoStr = devolvido ? dataDevolucao.format(FORMATO) : "Ainda não devolvido";
        return "Livro: " + livro.getTitulo()
                + " | Usuário: " + usuario.getNome()
                + " | Emprestado em: " + dataEmprestimo.format(FORMATO)
                + " | Devolução: " + devolucaoStr;
    }
}
