package desafios_praticos.encapsulamento.pontos_alunos;

public class Aluno {
    private String nome;
    private int pontos;
    private int nivel;

    public Aluno(String nome) {
        this.nome = nome;
    }

    public int ganharPontos(int pontos){
        return this.pontos += pontos;
    }

    public void exibirStatus(){
        if (this.pontos < 100 && this.pontos >= 0){
            this.nivel = 1;
        }else if (this.pontos < 200 && this.pontos > 100){
            this.nivel = 2;
        }else{
            this.nivel = 2;
        }

        System.out.printf("Aluno: %s\nPontos: %d\nNivel: %d\n", nome, pontos, nivel);
    }

}
