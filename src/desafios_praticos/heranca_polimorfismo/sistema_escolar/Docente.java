package desafios_praticos.heranca_polimorfismo.sistema_escolar;

public class Docente extends Pessoa{
    private String disciplina;

    public Docente(String nome, int idade, String materia) {
        super(nome, idade);
        this.disciplina = materia;
    }

    public void exibirDados() {
        System.out.println("Docente: " + getNome() + " - Idade: " + getIdade() + " - Disciplina: " + disciplina);
    }

    public String getMateria() {
        return disciplina;
    }
}
