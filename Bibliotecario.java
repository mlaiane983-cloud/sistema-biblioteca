/**
 * Representa um funcionário/bibliotecário responsável pelo sistema.
 * Herda de Pessoa.
 */
public class Bibliotecario extends Pessoa {

    private String matricula;
    private double salario;

    public Bibliotecario(String nome, String cpf, String matricula, double salario) {
        super(nome, cpf);
        this.matricula = matricula;
        this.salario = salario;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    // Sobrescrita do método da superclasse (polimorfismo)
    @Override
    public void exibirDados() {
        System.out.println("[Bibliotecário] Nome: " + getNome()
                + " | CPF: " + getCpf()
                + " | Matrícula: " + matricula);
    }
}
