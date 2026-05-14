package aprendizado_ativo.fundamentos_basicos.foreach_instanceof.produto;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Cria três objetos Produto com nome e preço.
        Produto produto1 = new Produto("Ar condicionado", 2000.0);
        Produto produto2 = new Produto("Aquecedor", 800.0);
        Produto produto3 = new Produto("Ventilador", 150.0);

        // ArrayList: lista dinâmica que armazena objetos do tipo Produto.
        ArrayList<Produto> listaProdutos = new ArrayList<>();
        listaProdutos.add(produto1);
        listaProdutos.add(produto2);
        listaProdutos.add(produto3);

        // Variável acumuladora: vai somar os preços de todos os produtos.
        double somaPrecos = 0;

        // For-each: percorre cada Produto da lista.
        // A cada iteração, 'produto' assume a referência do próximo elemento.
        for (Produto produto : listaProdutos) {
            // Acumula o preço do produto atual.
            // somaPrecos += produto.getPreco() equivale a:
            // somaPrecos = somaPrecos + produto.getPreco();
            somaPrecos += produto.getPreco();
        }

        // Calcula o preço médio: soma total dividida pelo número de produtos.
        // listaProdutos.size() retorna a quantidade de elementos na lista (3).
        double precoMedio = somaPrecos / listaProdutos.size();

        System.out.println("Preço médio dos produtos: " + precoMedio);
        System.out.println("-----------------------------------------------------");
    }
}