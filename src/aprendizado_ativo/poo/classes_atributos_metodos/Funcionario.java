package aprendizado_ativo.poo.classes_atributos_metodos;

// Classe ABSTRATA: não pode ser instanciada diretamente (não dá new Funcionario()).
// Serve como molde para as subclasses Gerente e Desenvolvedor.
public abstract class Funcionario {

    // protected: visível dentro da própria classe e nas subclasses (Gerente e Desenvolvedor).
    protected String nome;
    protected String cargo;
    protected double salario;
    protected int controleReajuste = 0;  // Controle interno: limita reajustes a 1 por objeto.

    // Construtor da classe abstrata. Será chamado pelas subclasses via super().
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    // Método concreto: as subclasses herdam esse comportamento.
    // Pode ser sobrescrito (@Override) para incluir informações específicas.
    public void exibirInformacoes() {
        System.out.printf("\nFuncionario %s - Salário: %.2f", nome, salario);
    }

    // Método concreto com regra de negócio: só permite um reajuste.
    public void reajustarSalario(double percentual) {
        if (controleReajuste >= 1) {
            System.out.println("\nNão pode fazer mais reajustes.");
        } else {
            controleReajuste++;
            salario += salario * (percentual / 100);
            System.out.printf("\nNovo salario de %s é %.2f ", nome, salario);
        }
    }

    // Sobrecarga do método reajustarSalario (mesmo nome, parâmetro diferente).
    // Reajuste fixo de R$ 500 (dissídio).
    public void reajustarSalario() {
        salario += 500;
        System.out.printf("\nSalário com dissídio de %s é %.2f", nome, salario);
    }

    // Método ABSTRATO: não tem corpo aqui.
    // Cada subclasse é OBRIGADA a implementar do seu jeito.
    public abstract void calcularPLR();
}