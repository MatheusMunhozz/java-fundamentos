package aprendizado_ativo.poo.interfaces.produto;

// Livro herda de Produto (extends) e implementa a interface Calculavel.
// Herança: reutiliza nome e preco de Produto.
// Interface: obriga a implementar calcularPrecoFinal().
public class Livro extends Produto implements Calculavel {

    private String autor;  // Atributo exclusivo de Livro

    // Construtor: recebe nome e preco (repassados para Produto via super) e o autor (exclusivo).
    public Livro(String nome, double preco, String autor) {
        super(nome, preco);  // Chama o construtor de Produto
        this.autor = autor;
    }

    // Implementação do contrato da interface.
    // Livro aplica 10% de desconto sobre o preço base (multiplica por 0.9).
    // Acessa diretamente o atributo 'preco' (protected) herdado de Produto.
    @Override
    public double calcularPrecoFinal() {
        return preco * 0.9;
    }
}