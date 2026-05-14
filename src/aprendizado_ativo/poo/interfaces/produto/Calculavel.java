package aprendizado_ativo.poo.interfaces.produto;

// Interface: define um contrato que outras classes devem cumprir.
// Toda classe que implementar Calculavel será obrigada a ter o método calcularPrecoFinal().
public interface Calculavel {

    // Método abstrato (sem corpo). A implementação fica a cargo das classes que assinarem a interface.
    public double calcularPrecoFinal();
}