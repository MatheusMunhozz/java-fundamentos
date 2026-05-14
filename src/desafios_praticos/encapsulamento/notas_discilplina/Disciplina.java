package desafios_praticos.encapsulamento.notas_discilplina;

import java.util.ArrayList;

public class Disciplina {
    private String nome;
    private ArrayList<Double> notas;

    public Disciplina(String nome) {
        this.nome = nome;
        this.notas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarNota(double nota){
        if (nota >= 0 && nota <= 10){
            notas.add(nota);
        }else{
            System.out.println("Nota inválida ignorada: " + nota);
        }
    }

    public int contarNotasvalidas(){
        return this.notas.size();
    }

    public double calcularMedia(){
        if (notas.isEmpty()) return 0;

        double soma = 0;

        for (Double nota : notas) {
            soma += nota;
        }

        return soma / this.notas.size();
    }
}
