package aprendizado_ativo.poo.classes_atributos_metodos;

public class Main {
    public static void main(String[] args) {

        // POLIMORFISMO: variável do tipo Funcionario (superclasse) aponta para um objeto Gerente (subclasse).
        // O compilador vê Funcionario, mas em execução os métodos do Gerente são chamados.
        Funcionario gerente = new Gerente("Mario", 15000);

        // CAST: para acessar métodos exclusivos de Gerente (setBonus, aprovarProjeto),
        // é necessário fazer o cast ((Gerente)gerente).
        ((Gerente)gerente).setBonus(1000);

        gerente.exibirInformacoes();          // Chama o método sobrescrito em Gerente.
        gerente.reajustarSalario(2);          // Método herdado de Funcionario.

        ((Gerente) gerente).aprovarProjeto("uso de IA nos codigos Java"); // Método da interface.

        // Desenvolvedor é declarado diretamente como seu tipo concreto.
        Desenvolvedor desenvolvedor = new Desenvolvedor("Carla", 12000, "Backend Java");

        desenvolvedor.reajustarSalario();     // Chama a sobrecarga sem parâmetros (dissídio).
        desenvolvedor.exibirInformacoes();
    }
}