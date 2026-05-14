package desafios_praticos.heranca_polimorfismo.sistemas_pagamentos;

public class BoletoBancario extends Pagamento{

    public BoletoBancario(double valor) {
        super(valor);
    }

    public double calcularTaxa(){
        return valor * 0.01;
    }

    @Override
    public void confirmarPagamento() {
        System.out.printf("Boleto de R$%.2f gerado com sucesso (Taxa: R$%.2f)\n",
                valor, calcularTaxa());
    }
}
