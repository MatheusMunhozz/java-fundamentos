package desafios_praticos.lacos_de_repeticao;

import java.util.Scanner;

public class NumerosPositivosNegativos {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        int positivos = 0;
        int negativos = 0;

        while (true){
            System.out.println("Digite um numero positivo ou negativo ou fim para encerrar: ");
            String entrada = leitor.nextLine();

            if (entrada.equalsIgnoreCase("fim")){
                break;
            }

            int numero = Integer.parseInt(entrada);

            if (numero > 0){
                positivos++;
            }else{
                negativos ++;

            }
        }

        System.out.println("Números positivos: " + positivos);
        System.out.println("Números negativos: " + negativos);

    }
}
