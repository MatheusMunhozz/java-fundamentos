package aprendizado_ativo.fundamentos_basicos.foreach_instanceof.linguagens;

import java.util.ArrayList; // Importação da classe ArrayList

public class Main {
    public static void main(String[] args) {

        // Cria um ArrayList que armazena Strings.
        // A lista inicia vazia.
        ArrayList<String> listaStrings = new ArrayList<>();

        // add() insere elementos no final da lista.
        listaStrings.add("Java");
        listaStrings.add("C++");
        listaStrings.add("Python");

        // Percorre cada elemento da lista, um por vez.
        // A cada iteração, a variável 'elemento' recebe o valor do próximo item.
        // Não precisa de índice (i), nem de size().
        for (String elemento : listaStrings) {
            System.out.println(elemento); // Imprime o elemento atual
        }
    }
}