package desafios_praticos.encapsulamento.pontos_alunos;

public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Matheus");

        aluno.ganharPontos(120);
        aluno.exibirStatus();

    }
}
