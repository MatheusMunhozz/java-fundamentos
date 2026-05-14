package desafios_praticos.encapsulamento.conta;

public class Main {
    public static void main(String[] args) {

        Conta c1 = new Conta("Matheus");
        c1.depositar(200);
        c1.exibirSaldo();
        c1.sacar(199);
        c1.exibirSaldo();

    }
}
