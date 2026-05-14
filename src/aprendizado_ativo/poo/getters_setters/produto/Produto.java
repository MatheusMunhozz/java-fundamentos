package aprendizado_ativo.poo.getters_setters.produto;

public class Produto {

    // Atributos privados (encapsulamento).
    private String nome;
    private double preco;

    /*
     * Método de comportamento: aplica 10% de desconto sobre o preço.
     * Acessa e modifica o atributo privado 'preco' diretamente,
     * pois está dentro da própria classe.
     */
    public void aplicarDesconto() {
        preco = preco - (preco * 0.10);  // Calcula o novo preço com desconto.
        System.out.println("O preço com desconto é de: " + preco + " reais.");
    }

    // Getters e Setters: permitem acesso controlado aos atributos.
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}