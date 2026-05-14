package aprendizado_ativo.poo.interfaces.conversao;

// INTERFACE: define um contrato (método que deve ser implementado).
// Não tem corpo, apenas a assinatura do método.
// Quem "assina" esse contrato é obrigado a implementar o método.
public interface ConversaoFinanceira {

    // Método abstrato implícito: todo método em interface é public e abstract por padrão.
    // Não tem corpo (não tem chaves {}).
    public void converterDolarParaReal();
}