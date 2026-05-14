package aprendizado_ativo.poo.interfaces.venda;

public class Main {
    public static void main(String[] args) {
        // Cria um Produto com nome, preço unitário e quantidade.
        Produto produto = new Produto("Mouse", 50.0, 8);

        // Cria um Servico com nome, preço base, quantidade e horas contratadas.
        Servico servico = new Servico("Limpeza de PC", 200.0, 1, 6);

        // Testa o método calcularPrecoTotal() de cada um.
        // Cada classe aplica sua própria regra de desconto.
        System.out.println("=== Produto ===");
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Preço unitário: R$ " + produto.getPreco());
        System.out.println("Quantidade: " + produto.getQuantidade());
        produto.calcularPrecoTotal();

        System.out.println("\n=== Serviço ===");
        System.out.println("Nome: " + servico.getNome());
        System.out.println("Preço base: R$ " + servico.getPreco());
        servico.calcularPrecoTotal();
    }
}
