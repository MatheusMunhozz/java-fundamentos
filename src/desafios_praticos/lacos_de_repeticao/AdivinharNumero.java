package desafios_praticos.lacos_de_repeticao;

import java.util.Random;
import java.util.Scanner;

public class AdivinharNumero {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Random gerador = new Random();
        int numeroGerado = gerador.nextInt(100);
        int tentativas = 0 ;
        int numeroDigitado = 0;

        while (tentativas < 7){

            System.out.println("Digite um número de 0 a 100: ");
            numeroDigitado = leitor.nextInt();

            if (numeroDigitado <= 100){

            tentativas++;


                if (numeroDigitado == numeroGerado) {
                    System.out.println("Parabéns você acertou o numero em: " + tentativas);
                    break;
                } else if (numeroDigitado < numeroGerado) {
                    System.out.println("O número digitado é menor que o número gerado. ");
                } else {
                    System.out.println("O número digitado é maior que o número gerado. ");
                }


                if (tentativas == 7 && numeroDigitado != numeroGerado) {
                    System.out.println("Você não conseguiu acertar o número gerado em 5 tentativas.O número era: " + numeroGerado);
                }
            }else{
                System.out.println("Digite um número válido!");
            }
            }
    }
}
