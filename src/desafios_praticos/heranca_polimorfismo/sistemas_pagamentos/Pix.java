package desafios_praticos.heranca_polimorfismo.sistemas_pagamentos;

public class Pix extends Pagamento {

    public Pix(double valor) {
        super(valor);
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Pagamento via Pix de R$%.2f confirmado\n",
                valor);
    }
}
