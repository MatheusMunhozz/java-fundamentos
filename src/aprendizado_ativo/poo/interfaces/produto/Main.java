package aprendizado_ativo.poo.interfaces.produto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto Livro. Aplica desconto de 10% no preço final.
        Livro livro = new Livro("Java Efetivo", 100.0, "Joshua Bloch");

        // Cria um objeto ProdutoFisico. Aplica acréscimo de 5% no preço final.
        ProdutoFisico produtoFisico = new ProdutoFisico("Notebook", 3500.0);

        // Exibe informações e o preço final de cada um.
        System.out.println("Produto: " + livro.getNome());
        System.out.println("Preço base: R$ " + livro.getPreco());
        System.out.println("Preço final (com desconto): R$ " + livro.calcularPrecoFinal());

        System.out.println("\nProduto: " + produtoFisico.getNome());
        System.out.println("Preço base: R$ " + produtoFisico.getPreco());
        System.out.println("Preço final (com acréscimo): R$ " + produtoFisico.calcularPrecoFinal());

        /*
         * Exemplo de polimorfismo via interface:
         * Uma lista de Calculavel pode armazenar diferentes tipos que implementam a interface.
         * O método calcularPrecoFinal() é chamado sem saber o tipo exato do objeto.
         */
        System.out.println("\n--- Todos os produtos (via interface) ---");
        ArrayList<Calculavel> listaCalculaveis = new ArrayList<>();
        listaCalculaveis.add(livro);
        listaCalculaveis.add(produtoFisico);

        for (Calculavel item : listaCalculaveis) {
            // O cast para Produto é necessário para acessar getNome(),
            // pois Calculavel só enxerga calcularPrecoFinal().
            Produto p = (Produto) item;
            System.out.println(p.getNome() + " - Preço final: R$ " + item.calcularPrecoFinal());
        }
    }
}
