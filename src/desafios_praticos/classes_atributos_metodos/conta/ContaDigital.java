package desafios_praticos.classes_atributos_metodos.conta;

public class ContaDigital {

    double saldo;

    public void zerarSaldo(){
        saldo = 0.0;
    }

    public void exibirSaldo(){
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }


}
