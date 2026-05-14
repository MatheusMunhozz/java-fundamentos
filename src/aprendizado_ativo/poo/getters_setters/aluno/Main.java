package aprendizado_ativo.poo.getters_setters.aluno;

public class Main {
    public static void main(String[] args) {
        // Cria um objeto Aluno (instância).
        Aluno aluno = new Aluno();

        // Usa os setters para definir os valores dos atributos privados.
        aluno.setNome("Matheus");
        aluno.setNota(85.0);
        aluno.setTotAulas(10);

        // Usa os getters para acessar os valores e exibir no console.
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Nota: " + aluno.getNota());
        System.out.println("Total de aulas: " + aluno.getTotAulas());

        // Chama o método calcularMedia, que usa os atributos internamente.
        System.out.print("Média: ");
        aluno.calcularMedia();
    }
}
