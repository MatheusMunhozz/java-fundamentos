package desafios_praticos.lacos_de_repeticao;

import java.util.ArrayList;
import java.util.Scanner;

public class ListaDeConvidados {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        ArrayList<String> convidados = new ArrayList<>();

        while (true){
            System.out.println("Digite o nome do convidado (ou 'ver' para visualizar a lista, 'sair' para terminar): ");
            String nome = leitor.nextLine().trim();

            if (nome.equalsIgnoreCase("Sair")){
                System.out.println("Programa finalizado.");
                break;
            }


            if (nome.equalsIgnoreCase("Ver")){

                System.out.println("Lista de convidados: " + convidados);
                continue;
            }

            boolean jaExiste = false;
            for (String convidado : convidados) {
                if (convidado.toLowerCase().equals(nome)){
                    jaExiste = true;
                    break;
                }
            } if (jaExiste) {
                System.out.println("O nome " + nome + " já está na lista de convidados.");
            } else {
                convidados.add(nome);
                System.out.println(nome + " foi adicionado à lista de convidados.");
            }

        }





        

    }


}
