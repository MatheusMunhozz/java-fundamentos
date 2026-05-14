package desafios_praticos.encapsulamento.login_alunos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Usuario aluno = new Usuario("aluno2026", "escola123");

        int tentativasRestantes = 3;

        while (tentativasRestantes > 0){
            System.out.println("Digite o seu usuario: ");
            String usuario = sc.nextLine();

            System.out.println("Digite sua senha: ");
            String senha = sc.nextLine();

            if (aluno.validarSenha(usuario, senha)){
                System.out.println("Login bem sucedido!");
                break;
            }else{
                tentativasRestantes--;
            }

            if (tentativasRestantes == 0){
                System.out.println("Acesso bloqueado!");
                break;
            }else {
                System.out.println("Senha incorreta!");
                System.out.println("tentaivas restantes: " + tentativasRestantes);
            }

        }

    }
}
