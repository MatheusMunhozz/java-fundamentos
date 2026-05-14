package aprendizado_ativo.fundamentos_basicos.foreach_instanceof.conta;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Criação de três objetos ContaBancaria com número e saldo inicial.
        ContaBancaria conta1 = new ContaBancaria(101, 1500.0);
        ContaBancaria conta2 = new ContaBancaria(102, 2500.0);
        ContaBancaria conta3 = new ContaBancaria(103, 1800.0);

        // ArrayList: estrutura de dados dinâmica que armazena referências para objetos.
        // Neste caso, guarda objetos do tipo ContaBancaria.
        ArrayList<ContaBancaria> listaContas = new ArrayList<>();

        // add(): insere cada referência de conta no final da lista.
        listaContas.add(conta1);
        listaContas.add(conta2);
        listaContas.add(conta3);

        // Inicializa a variável de maior saldo com o primeiro elemento da lista.
        // Isso evita ter que usar um valor arbitrário (ex: 0) como referência.
        ContaBancaria contaMaiorSaldo = listaContas.get(0);

        // FOR-EACH (enhanced for): percorre cada elemento da lista.
        // A cada iteração, a variável 'conta' assume a referência do próximo elemento.
        for (ContaBancaria conta : listaContas) {
            // Compara o saldo da conta atual com o saldo da conta armazenada como maior.
            // Se a conta atual tiver saldo MAIOR, ela se torna a nova referência.
            if (contaMaiorSaldo.getSaldo() < conta.getSaldo()) {
                contaMaiorSaldo = conta;
            }
        }

        // Exibe o número da conta e o saldo da conta com maior saldo encontrado.
        System.out.println("A conta com maior saldo é a "
                + contaMaiorSaldo.getNumeroConta()
                + " com " + contaMaiorSaldo.getSaldo() + " de saldo.");
    }
}