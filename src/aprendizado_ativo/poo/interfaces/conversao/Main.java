package aprendizado_ativo.poo.interfaces.conversao;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto ConversorMoeda.
        ConversorMoeda conversor = new ConversorMoeda();

        // Define o valor em dólar via setter.
        conversor.setValorDolar(100.0);

        // Exibe o valor em dólar.
        System.out.println("Valor em dólar: U$ " + conversor.getValorDolar());

        // Chama o método que cumpre o contrato da interface.
        conversor.converterDolarParaReal();

        // Exibe o resultado da conversão via getter.
        System.out.println("Valor em reais (via getter): R$ " + conversor.getValorReal());
    }
}
