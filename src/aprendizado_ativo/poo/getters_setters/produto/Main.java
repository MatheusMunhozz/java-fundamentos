package aprendizado_ativo.poo.getters_setters.produto;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto Produto e define seus atributos via setters.
        Produto produto = new Produto();
        produto.setNome("Notebook");
        produto.setPreco(3500.0);

        // Exibe os dados antes do desconto.
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço original: R$ " + produto.getPreco());

        // Aplica o desconto e exibe o resultado (o método já imprime).
        produto.aplicarDesconto();

        // Exibe o preço atualizado usando o getter.
        System.out.println("Preço após desconto (via getter): R$ " + produto.getPreco());
    }
}
