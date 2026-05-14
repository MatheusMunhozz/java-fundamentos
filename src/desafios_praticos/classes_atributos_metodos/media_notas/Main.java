package desafios_praticos.classes_atributos_metodos.media_notas;

public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nome = "João Silva";
        aluno.nota1 = 6.5;
        aluno.nota2 = 7.5;

        aluno.mostrarResultado();
    }
}
