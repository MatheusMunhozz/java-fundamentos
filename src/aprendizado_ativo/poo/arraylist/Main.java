package aprendizado_ativo.poo.arraylist;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        /*
         * Aqui três objetos Pessoa são criados e armazenados em variáveis separadas.
         * Cada variável (p1, p2, p3) guarda a referência para um objeto distinto no heap.
         * Depois, os setters preenchem os atributos nome e idade de cada um.
         * (Há um erro: p3 não recebe idade porque p2.setIdade foi usado duas vezes.)
         */
        Pessoa p1 = new Pessoa();
        Pessoa p2 = new Pessoa();
        Pessoa p3 = new Pessoa();
        p1.setNome("Matheus");
        p2.setNome("Alexandre");
        p3.setNome("Leandra");
        p1.setIdade(18);
        p2.setIdade(49);
        p2.setIdade(48); // Aqui p3 fica sem idade

        /*
         * Um ArrayList é criado para armazenar referências do tipo Pessoa.
         * Os três objetos são adicionados à lista.
         */
        ArrayList<Pessoa> listaDePessoa = new ArrayList();
        listaDePessoa.add(p1);
        listaDePessoa.add(p2);
        listaDePessoa.add(p3);

        /*
         * size() retorna a quantidade de elementos na lista (3).
         * get(0) retorna o primeiro elemento (índice 0), que é o objeto referenciado por p1.
         */
        System.out.println("Funcionou! Tamanho: " + listaDePessoa.size());
        System.out.println(listaDePessoa.get(0));
    }
}
