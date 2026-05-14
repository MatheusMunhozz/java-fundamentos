package desafios_praticos.lacos_de_repeticao;

import java.util.Scanner;

public class Senha {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        String senhaCorreta = "1234";
        System.out.println("Digite sua senha: ");


        for (int tentativas = 3; tentativas > 0 ; tentativas--) {
            String senha = leitor.nextLine();
            if (senha.equals(senhaCorreta)){
                System.out.println("Senha correta! Acesso concedido!");
                break;
            }else if (tentativas > 1){
                System.out.println("Senha incorreta. Você tem " + (tentativas - 1) + " tentativas restantes.");
            }else{
                System.out.println("Conta bloqueada temporariamente.");
            }
        }


    }
}
