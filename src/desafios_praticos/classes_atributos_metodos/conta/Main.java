package desafios_praticos.classes_atributos_metodos.conta;

public class Main {
    public static void main(String[] args) {

        ContaDigital conta = new ContaDigital();
        conta.saldo = 1579.42;

        conta.exibirSaldo();
        conta.zerarSaldo();
        conta.exibirSaldo();

    }
}
