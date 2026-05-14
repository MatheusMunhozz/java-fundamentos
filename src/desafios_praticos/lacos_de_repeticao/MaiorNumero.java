package desafios_praticos.lacos_de_repeticao;

import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite os números separados por espaço: ");
        String[] numerosStr = leitura.nextLine().split(" ");
        int maior = Integer.MIN_VALUE;

        for (String numero : numerosStr) {

            int num = Integer.parseInt(numero);
            if (num > maior){
                maior = num;
            }

        }

        System.out.println("O maior número é: " + maior);






    }
}
