package desafios_praticos.heranca_polimorfismo.sistemas_pagamentos;

public class Pagamento {
    protected double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

public double calcularTaxa(){
        return valor * 0.0;
}

    public void confirmarPagamento(){
        System.out.printf("Pagamento de R$%.2f confirmado\n",
                valor, calcularTaxa());
    }
}
