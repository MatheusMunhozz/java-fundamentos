package desafios_praticos.heranca_polimorfismo.sistema_escolar;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Matheus",17,8);
        Aluno aluno2 = new Aluno("Júlia",15,5);

        Docente docente1 = new Docente("Marta", 40,"Matemática");
        Docente docente2 = new Docente("Roberto", 38,"História");

        aluno1.exibirDados();
        aluno2.exibirDados();

        docente1.exibirDados();
        docente2.exibirDados();
    }
}
