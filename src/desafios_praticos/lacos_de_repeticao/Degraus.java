package desafios_praticos.lacos_de_repeticao;

import java.util.Scanner;

public class Degraus {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite a quantidade de degraus: ");
        int degrau = leitura.nextInt();


        for (int i = 1; i <= degrau ; i++) {
            System.out.println("subindo degrau : " + i);
        }
        System.out.println("Você chegou ao topo.");

    }
}
