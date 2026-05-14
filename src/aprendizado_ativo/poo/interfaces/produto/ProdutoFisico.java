package aprendizado_ativo.poo.interfaces.produto;

// ProdutoFisico herda de Produto e implementa Calculavel.
// Mesma estrutura de Livro, mas com regra de preço diferente.
public class ProdutoFisico extends Produto implements Calculavel {

    // Construtor: repassa nome e preco para Produto via super().
    public ProdutoFisico(String nome, double preco) {
        super(nome, preco);
    }

    // Implementação do contrato da interface.
    // ProdutoFisico aplica 5% de acréscimo sobre o preço base (multiplica por 1.05).
    @Override
    public double calcularPrecoFinal() {
        return preco * 1.05;
    }
}