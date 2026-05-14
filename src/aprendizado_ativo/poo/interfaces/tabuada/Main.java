package aprendizado_ativo.poo.interfaces.tabuada;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto TabuadaMultiplicacao.
        TabuadaMultiplicacao tabuada = new TabuadaMultiplicacao();

        // Chama o método que cumpre o contrato da interface Tabuada.
        // Exibe a tabuada de multiplicação do número 7.
        tabuada.mostrarTabuada(7);
    }
}
