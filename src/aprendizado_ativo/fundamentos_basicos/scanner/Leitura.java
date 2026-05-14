package aprendizado_ativo.fundamentos_basicos.scanner;

import java.util.Scanner;  // Importa a classe Scanner do pacote java.util

public class Leitura {

    public static void main(String[] args) {

        /*
         * Scanner: classe usada para ler dados de entrada.
         * System.in representa o teclado (entrada padrão do sistema).
         * A variável 'leitura' será usada para capturar o que o usuário digitar.
         */
        Scanner leitura = new Scanner(System.in);

        // nextLine(): lê uma linha inteira de texto (até o Enter).
        System.out.println("Digite seu filme favorito");
        String filme = leitura.nextLine();

        System.out.println("O seu filme favorito é: " + filme);

        // nextInt(): lê um número inteiro digitado pelo usuário.
        System.out.println("Digite o ano de lançamento ");
        int anoDeLancamento = leitura.nextInt();

        System.out.println("Ano de lançamento: " + anoDeLancamento);

        // nextDouble(): lê um número decimal digitado pelo usuário.
        System.out.println("Digite sua avalição: ");
        double avaliacao = leitura.nextDouble();

        System.out.println(avaliacao);

        // Boa prática: fechar o Scanner após o uso para liberar o recurso.
        leitura.close();
    }
}