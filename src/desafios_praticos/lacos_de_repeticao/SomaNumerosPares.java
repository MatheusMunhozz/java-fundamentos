package desafios_praticos.lacos_de_repeticao;

public class SomaNumerosPares {
    public static void main(String[] args) {

        int soma = 0;

        for (int i = 0; i <= 100 ; i++) {

            if (i % 2 == 0){
                soma += i;
            }

        }

        System.out.println("A soma dos números pares de 1 a 100 é: " + soma);


    }
}
