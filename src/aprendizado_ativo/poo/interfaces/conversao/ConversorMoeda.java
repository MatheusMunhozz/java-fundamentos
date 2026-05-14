package aprendizado_ativo.poo.interfaces.conversao;

// IMPLEMENTS: esta classe "assina o contrato" da interface ConversaoFinanceira.
// Isso a obriga a ter o método converterDolarParaReal().
public class ConversorMoeda implements ConversaoFinanceira {

    // Atributos privados (encapsulamento).
    private double valorDolar;   // Valor em dólar a ser convertido
    private double valorReal;    // Resultado da conversão
    private double cotDolar;     // Cotação do dólar (definida no construtor)

    // Construtor: define a cotação fixa (R$ 4,96) ao criar o objeto.
    public ConversorMoeda() {
        cotDolar = 4.96;
    }

    // @Override: indica que este método está cumprindo o contrato da interface.
    // É aqui que o "como" é definido: a lógica real da conversão.
    @Override
    public void converterDolarParaReal() {
        valorReal = valorDolar * cotDolar;
        System.out.println("O valor de " + valorDolar
                + " dolares foi convertido, agora você tem "
                + valorReal + " reais.");
    }

    // Getter e Setter de valorDolar (o valor que o usuário informa)
    public double getValorDolar() {
        return valorDolar;
    }

    public void setValorDolar(double valorDolar) {
        this.valorDolar = valorDolar;
    }

    // Getter e Setter de valorReal (o resultado da conversão)
    public double getValorReal() {
        return valorReal;
    }

    public void setValorReal(double valorReal) {
        this.valorReal = valorReal;
    }
}