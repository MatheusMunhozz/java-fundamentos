package aprendizado_ativo.fundamentos_basicos.lacos_de_repeticao;

import java.util.Scanner;  // Importa a classe Scanner

public class OutroLoop {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in); // Scanner para ler o teclado

        double mediaAvaliacao = 0;  // Variável acumuladora: soma das notas válidas
        double nota = 0;            // Armazena a nota digitada a cada iteração
        int totalDeNotas = 0;       // Contador: quantas notas válidas foram digitadas

        /*
         * Loop WHILE: repete ENQUANTO a condição for verdadeira.
         * Aqui, o loop continua até o usuário digitar -1 (flag de saída).
         * Diferente do for, não sabemos quantas vezes o usuário vai digitar notas.
         */
        while (nota != -1) {
            System.out.println("Digite a nota que você da ao filme ou -1 para encerrar: ");
            nota = leitura.nextDouble();   // Lê a nota digitada

            // Se a nota NÃO for -1 (flag de saída), processa normalmente.
            if (nota != -1) {
                mediaAvaliacao += nota;    // Acumula a nota na soma total
                totalDeNotas++;            // Incrementa o contador de notas válidas
            }
        }

        // Calcula e exibe a média: soma total dividida pelo número de notas válidas.
        // Se totalDeNotas for 0, ocorre divisão por zero (não tratado neste exemplo).
        System.out.println("A média das avaliações é " + mediaAvaliacao / totalDeNotas);

        leitura.close(); // Fecha o Scanner (boa prática)
    }
}