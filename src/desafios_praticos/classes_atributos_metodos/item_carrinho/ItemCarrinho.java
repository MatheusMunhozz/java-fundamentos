package desafios_praticos.classes_atributos_metodos.item_carrinho;

public class ItemCarrinho {
    String nome;
    double preco;
    int quantidade;

    public double calcularTotal(){
        return preco * quantidade;
    }


}
