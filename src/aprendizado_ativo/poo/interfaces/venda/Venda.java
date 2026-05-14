package aprendizado_ativo.poo.interfaces.venda;

// Classe ABSTRATA: não pode ser instanciada diretamente.
// Serve como molde para Produto e Servico, que herdam seus atributos e getters/setters.
public abstract class Venda {

    // Atributos privados: encapsulados, acesso apenas via getters/setters.
    private String nome;
    private double preco;
    private int quantidade;
    private double precoFinal;
    private double desconto;

    // Construtor: será chamado pelas subclasses via super().
    public Venda(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters (acesso controlado aos atributos privados).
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

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public void setPrecoFinal(double precoFinal) {
        this.precoFinal = precoFinal;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }
}