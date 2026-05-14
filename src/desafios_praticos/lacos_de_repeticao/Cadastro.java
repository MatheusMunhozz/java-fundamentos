package desafios_praticos.lacos_de_repeticao;

import java.util.Scanner;

public class Cadastro {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        String nome;

        do {
            System.out.println("Digite seu nome: ");
           nome = leitor.nextLine();

            if (nome.length() < 3){
                System.out.println("Nome invalido tente novamente.");
            }
        }while (nome.length() < 3);


        System.out.println("Nome \"" + nome + "\" cadastrado com sucesso!");
            leitor.close();


    }
}
