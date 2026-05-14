package desafios_praticos.encapsulamento.agenda_de_contatos;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Contato> lista =new ArrayList<>();

        lista.add(new Contato("João Silva", "(11) 99999-0000"));
        lista.add(new Contato("Luana Santos", "(21) 98888-0000"));
        lista.add(new Contato("Pedro Oliveira", "(31) 97777-0000"));

        System.out.println("Lista de contatos");
        int indice = 0;

        for (Contato contato : lista) {
            indice++;
            System.out.printf("%d. %s - %s\n", indice, contato.getNome(), contato.getTelefone());
        }

    }
}
