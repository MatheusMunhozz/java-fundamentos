package desafios_praticos.fundamentos_basicos_java;

import java.util.Scanner;

public class DesafioContaBancaria {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        String nome = "Matheus Munhoz";
        String tipoConta = "Conta Corrente";
        double saldo = 2500;
        int opcao = 0;
        double valorDeTransferencia = 0;


        System.out.println("-------------------------------------------------");
        System.out.println("Dados iniciais do cliente: ");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo inicial: " + saldo);
        System.out.println("-------------------------------------------------");

        System.out.println("-------------------------------------------------");
        System.out.println("Operações");
        System.out.println("1 - Consultar saldos");
        System.out.println("2 - Depositar valor");
        System.out.println("3 - Transferir valor");
        System.out.println("4 - Sair");

        while (opcao != 4){

            System.out.println("Digite a opção desejada:");
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("O saldo da sua conta é de: " + saldo + " reais.");
                    break;
                case 2:
                    System.out.println("Digite o valor que você quer depositar: ");
                    saldo += leitor.nextInt();
                    System.out.println("Seu saldo atualizado é de: " + saldo + " reais.");
                    break;
                case 3:
                    System.out.println("Digite quanto você quer transferir: ");
                    valorDeTransferencia = leitor.nextInt();
                    if (valorDeTransferencia <= saldo) {
                        saldo -= valorDeTransferencia;
                        System.out.println("Seu saldo agora é de " + saldo + " reais.");
                    } else {
                        System.out.println("Não é possivel transferir um valor maior que seu saldo");
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");

            }
        }System.out.println("Saindo...");
    }
}
