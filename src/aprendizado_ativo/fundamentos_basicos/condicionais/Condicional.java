package aprendizado_ativo.fundamentos_basicos.condicionais;

public class Condicional {
    public static void main(String[] args) {

        // Variáveis com dados do filme
        int anoDeLancamneto = 1986;      // Ano de lançamento
        boolean incluidoNoPlano = true;  // Se está incluído no plano do cliente
        double notaDoFilme = 8.1;        // Nota do filme (não usada neste exemplo)
        String tipoPlamo = "Plus";       // Tipo do plano do cliente

        /*
         * IF/ELSE: estrutura de decisão.
         * Se a condição entre parênteses for verdadeira, executa o primeiro bloco(if).
         * Caso contrário, executa o bloco do else.
         */
        if (anoDeLancamneto >= 2022) {
            System.out.println("Lançamento que os clientes estão curtindo!");
        } else {
            System.out.println("Filme retrô, que vale a pena assitir!");
        }

        /*
         * Condição composta com operadores lógicos:
         * || (OU): basta UMA das condições ser verdadeira para entrar no if.
         * == : compara valores primitivos (boolean, int, etc.) ou referências.
         * .equals(): compara o CONTEÚDO de duas Strings (nunca use == com String).
         *
         * Tradução: "Se incluidoNoPlano for true OU o tipo de plano for igual a 'Plus'"
         */
        if (incluidoNoPlano == true || tipoPlamo.equals("Plus")) {
            System.out.println("Filme liberado!");
        } else {
            System.out.println("Deve pagar a locação.");
        }
    }
}