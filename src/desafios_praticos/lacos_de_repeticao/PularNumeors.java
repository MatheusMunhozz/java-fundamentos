package desafios_praticos.lacos_de_repeticao;

import java.util.Scanner;

public class PularNumeors {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int limite = scanner.nextInt();

        for (int i = 0; i < limite; i++) {
            if (i % 10 == 5){
                continue;
            }
            System.out.println(i + " ");
        }

    }
}
