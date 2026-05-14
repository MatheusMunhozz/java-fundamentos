package aprendizado_ativo.poo.interfaces.venda;

// Servico HERDA de Venda (extends) e IMPLEMENTA a interface Vendavel.
// Adiciona o atributo exclusivo 'horas'.
public class Servico extends Venda implements Vendavel {

    private int horas;  // Atributo exclusivo de Servico

    // Construtor: repassa nome, preco e quantidade para Venda via super().
    // O atributo 'horas' é definido diretamente.
    public Servico(String nome, double preco, int quantidade, int horas) {
        super(nome, preco, quantidade);
        this.horas = horas;
    }

    // Implementação do contrato da interface.
    // Aplica desconto baseado na quantidade de horas contratadas.
    @Override
    public double calcularPrecoTotal() {

        // Menos de 5 horas: sem desconto. Preço final = preço base.
        if (horas < 5) {
            setPrecoFinal(getPreco());
            System.out.println(getPrecoFinal());
            return getPrecoFinal();
        }
        // 10 horas ou mais: desconto de 15% sobre o preço base.
        else if (horas >= 10) {
            setDesconto(getPreco() * 0.15);
            setPrecoFinal(getPreco() - getDesconto());
            System.out.println(getPrecoFinal());
            return getPrecoFinal();
        }
        // De 5 a 9 horas: desconto de 8% sobre o preço base.
        else if (horas >= 5) {
            setDesconto(getPreco() * 0.08);
            setPrecoFinal(getPreco() - getDesconto());
            System.out.println(getPrecoFinal());
            return getPrecoFinal();
        }

        // Retorno padrão (não deveria chegar aqui, mas o compilador exige).
        return 0;
    }
}