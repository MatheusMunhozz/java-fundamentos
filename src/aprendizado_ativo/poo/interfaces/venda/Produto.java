package aprendizado_ativo.poo.interfaces.venda;

// Produto HERDA de Venda (extends) e IMPLEMENTA a interface Vendavel.
// Herda todos os atributos e getters/setters de Venda.
// É obrigado a implementar calcularPrecoTotal().
public class Produto extends Venda implements Vendavel {

    // Construtor: repassa nome, preco e quantidade para Venda via super().
    public Produto(String nome, double preco, int quantidade) {
        super(nome, preco, quantidade);
    }

    // Implementação do contrato da interface.
    // Aplica desconto progressivo baseado na quantidade comprada.
    @Override
    public double calcularPrecoTotal() {
        double desconto = 0;

        // Se a quantidade for 10 ou mais, desconto de 10%.
        if (getQuantidade() >= 10) {
            desconto = 0.10;
        }
        // Se a quantidade for entre 5 e 9, desconto de 5%.
        else if (getQuantidade() >= 5) {
            desconto = 0.05;
        }

        // Calcula o preço final aplicando o desconto ao preço unitário.
        setPrecoFinal(getPreco() * (1 - desconto));
        System.out.println("Preço final: R$ " + getPrecoFinal());

        return getPrecoFinal();
    }
}