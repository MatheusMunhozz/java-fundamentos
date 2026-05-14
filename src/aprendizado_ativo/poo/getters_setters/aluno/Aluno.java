package aprendizado_ativo.poo.getters_setters.aluno;

public class Aluno {

    // Atributos privados (encapsulamento):
    // Só podem ser acessados ou modificados através dos métodos getters e setters.
    private String nome;
    private double nota;
    private int totAulas;

    // Método que calcula e exibe a média do aluno.
    // Acessa diretamente os atributos privados, pois está dentro da própria classe.
    public void calcularMedia() {
        double resultado = nota / totAulas;  // Divide a nota pelo total de aulas
        System.out.println(resultado);
    }

    // Getter: permite LEITURA do atributo privado nome.
    public String getNome() {
        return nome;
    }

    // Setter: permite ESCRITA no atributo privado nome.
    public void setNome(String nome) {
        this.nome = nome;  // 'this.nome' refere-se ao atributo; 'nome' é o parâmetro.
    }

    // Getter de nota: permite apenas leitura (sem setter, nota seria definida internamente ou no construtor).
    // Neste código, há setter abaixo, então a leitura e a escrita são permitidas.
    public double getNota() {
        return nota;
    }

    // Getter de totAulas: permite leitura.
    public int getTotAulas() {
        return totAulas;
    }

    // Setter de totAulas: permite escrita.
    public void setTotAulas(int totAulas) {
        this.totAulas = totAulas;
    }

    // Setter de nota: permite escrita.
    public void setNota(double nota) {
        this.nota = nota;
    }
}