package desafios_praticos.classes_atributos_metodos.item_estoque;

public class Main {
    public static void main(String[] args) {
        ItemEstoque item = new ItemEstoque();
        item.nome = "Camiseta";
        item.quantidade = 10;

        item.vender(3);
        item.vender(7);
    }
}