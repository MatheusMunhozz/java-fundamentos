package desafios_praticos.classes_atributos_metodos.produto;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    public void exibirInformacoes(){
        System.out.println("produto: " + nome);
        System.out.printf("Preço: R$ %.2f\n", preco);
        System.out.println("Quantidade: " + quantidade);
    }
}
