package aprendizado_ativo.fundamentos_basicos.lacos_de_repeticao;

import java.util.Scanner;  // Importa a classe Scanner

public class Loop {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in); // Scanner para ler o teclado

        double mediaAvalicao = 0;  // Variável acumuladora: vai somar as notas digitadas
        double nota = 0;           // Variável que guarda a nota digitada a cada iteração

        /*
         * Loop FOR: repete o bloco 3 vezes (i = 0, i = 1, i = 2).
         * - int i = 0: inicializa o contador.
         * - i < 3: condição de parada (enquanto i for menor que 3).
         * - i++: incrementa i em 1 a cada volta.
         */
        for (int i = 0; i < 3; i++) {
            System.out.println("Diga a sua avaliação para o filme: ");
            nota = leitura.nextDouble();   // Lê a nota digitada (número decimal)

            // Acumulador: soma a nota lida ao total já armazenado.
            // Equivale a: mediaAvalicao = mediaAvalicao + nota;
            mediaAvalicao += nota;
        }

        // Calcula e exibe a média: soma total dividida pelo número de avaliações (3).
        System.out.println("Média de avaliações " + mediaAvalicao / 3);

        leitura.close(); // Fecha o Scanner (boa prática)
    }
}