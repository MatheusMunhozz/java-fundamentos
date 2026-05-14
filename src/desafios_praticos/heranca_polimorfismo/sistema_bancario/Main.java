package desafios_praticos.heranca_polimorfismo.sistema_bancario;

public class Main {
    public static void main(String[] args) {
        OperacaoBancaria deposito = new Deposito(200.00);
        OperacaoBancaria saque = new Saque(50.5);

        deposito.executar();
    }
}
