/**
 * Classe base que representa uma pessoa no sistema.
 * Serve de superclasse para Usuario e Bibliotecario (herança).
 */
public class Pessoa {

    private String nome;
    private String cpf;

    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // Método que será sobrescrito pelas subclasses (polimorfismo)
    public void exibirDados() {
        System.out.println("Nome: " + nome + " | CPF: " + cpf);
    }
}
