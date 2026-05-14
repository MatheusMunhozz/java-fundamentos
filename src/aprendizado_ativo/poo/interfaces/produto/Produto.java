package aprendizado_ativo.poo.interfaces.produto;

// Classe base (superclasse) para Livro e ProdutoFisico.
// Não implementa Calculavel; cada subclasse decide se implementa ou não.
public class Produto {

    // Atributos protected: visíveis dentro da própria classe e nas subclasses (Livro e ProdutoFisico).
    // Não são public (não expostos diretamente fora da hierarquia), mas as subclasses podem acessá-los.
    protected String nome;
    protected double preco;

    // Construtor: será chamado pelas subclasses via super().
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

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