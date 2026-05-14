package desafios_praticos.heranca_polimorfismo.identificando_estudante;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Fernanda", "regular");
        Bolsista aluno2 = new Bolsista("Lucas");

        aluno1.identificar();
        aluno2.identificar();

    }
}
