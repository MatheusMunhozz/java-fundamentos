package aprendizado_ativo.poo.classes_atributos_metodos;

// Gerente HERDA de Funcionario (extends) e IMPLEMENTA a interface Aprovador.
// Recebe todos os atributos e métodos não-privados de Funcionario.
public class Gerente extends Funcionario implements Aprovador {

    private double bonus;  // Atributo exclusivo de Gerente

    // Construtor chama o construtor da superclasse (Funcionario) com super().
    public Gerente(String nome, double salario) {
        super(nome, salario);  // Obrigatório: Funcionario não tem construtor vazio.
    }

    // Sobrescrita: substitui o método da superclasse para incluir o bônus.
    @Override
    public void exibirInformacoes() {
        System.out.printf("Gerente: %s - salário %.2f - bônus: %.2f", nome, salario, bonus);
    }

    // Implementação obrigatória do método abstrato da superclasse.
    @Override
    public void calcularPLR() {
        System.out.println("PLR do gerente");
    }

    // Implementação obrigatória do método da interface Aprovador.
    @Override
    public void aprovarProjeto(String nomeProjeto) {
        System.out.printf("\nGerente %s aprovou o projeto %s", nome, nomeProjeto);
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}