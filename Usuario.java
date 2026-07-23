/**
 * Representa um usuário (leitor) da biblioteca.
 * Herda de Pessoa.
 */
public class Usuario extends Pessoa {

    private String telefone;
    private int totalEmprestimos;

    public Usuario(String nome, String cpf, String telefone) {
        super(nome, cpf);
        this.telefone = telefone;
        this.totalEmprestimos = 0;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getTotalEmprestimos() {
        return totalEmprestimos;
    }

    public void incrementarEmprestimos() {
        this.totalEmprestimos++;
    }

    // Sobrescrita do método da superclasse (polimorfismo)
    @Override
    public void exibirDados() {
        System.out.println("[Usuário] Nome: " + getNome()
                + " | CPF: " + getCpf()
                + " | Telefone: " + telefone
                + " | Empréstimos realizados: " + totalEmprestimos);
    }
}
