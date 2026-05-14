package aprendizado_ativo.poo.classes_atributos_metodos;

// Desenvolvedor HERDA de Funcionario (não implementa Aprovador).
public class Desenvolvedor extends Funcionario {

    private String stack;  // Atributo exclusivo de Desenvolvedor

    // Construtor recebe parâmetros específicos e repassa nome/salario para a superclasse.
    public Desenvolvedor(String nome, double salario, String stack) {
        super(nome, salario);
        this.stack = stack;
    }

    // Sobrescrita: inclui a stack na exibição.
    @Override
    public void exibirInformacoes() {
        System.out.printf("\nDesenvolvedor: %s salário %.2f - Stack: %s", nome, salario, stack);
    }

    // Implementação obrigatória do método abstrato.
    @Override
    public void calcularPLR() {
        System.out.println("PLR do desenvolvedor");
    }
}