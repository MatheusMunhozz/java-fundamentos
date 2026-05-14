package desafios_praticos.classes_atributos_metodos.pedido_livro;

public class PedidoLivro {
    String titulo;
    int diasAtraso;

    public double calcularMulta(){
        return diasAtraso * 2.50;
    }

    public void exibirDetalhes(){
    double multa = calcularMulta();
        System.out.printf("Livro: %s | Multa por %d dias de atraso: R$ %.2f%n",
                titulo, diasAtraso, multa);
    }

    }

