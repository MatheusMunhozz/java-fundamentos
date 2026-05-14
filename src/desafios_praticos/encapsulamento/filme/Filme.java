package desafios_praticos.encapsulamento.filme;

import java.util.ArrayList;

public class Filme {
    private String titulo;
    private ArrayList<Integer> avaliacoes;

    public Filme(String titulo) {
        this.titulo = titulo;
        this.avaliacoes = new ArrayList<>();
    }

    public void adicionarAvaliacao(int nota){
        if (nota >= 1 && nota <= 5){
            avaliacoes.add(nota);
        }else{
            System.out.println("Nota inválida. Por favor, insira um valor entre 1 e 5.");
        }
    }

    public double calcularMedia(){
        int soma = 0;

        for (Integer avaliacao : avaliacoes) {
            soma += avaliacao;
        }
        return (double) soma / avaliacoes.size();
    }

    public String getTitulo() {
        return titulo;
    }

    public ArrayList<Integer> getAvaliacoes() {
        return avaliacoes;
    }
}
