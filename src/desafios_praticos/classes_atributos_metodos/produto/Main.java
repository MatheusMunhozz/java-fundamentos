package desafios_praticos.classes_atributos_metodos.produto;

public class Main {
    public static void main(String[] args) {

        Produto p = new Produto();

        p.nome = "Mouse gamer";
        p.preco = 159.9;
        p.quantidade = 25;

        p.exibirInformacoes();

    }
}
