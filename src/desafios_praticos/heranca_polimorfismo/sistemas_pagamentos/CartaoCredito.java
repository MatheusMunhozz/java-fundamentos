package desafios_praticos.heranca_polimorfismo.sistemas_pagamentos;

public class CartaoCredito extends Pagamento {

    public CartaoCredito(double valor) {
        super(valor);
    }

    public double calcularTaxa(){
        return valor * 0.03;
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Pagamento de R$%.2f confirmado no Cartão de Crédito (Taxa: R$%.2f)\n",
                valor, calcularTaxa());
    }

}
