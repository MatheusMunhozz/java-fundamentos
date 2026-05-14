package desafios_praticos.classes_atributos_metodos.media_notas;

public class Aluno {
    String nome;
    double nota1;
    double nota2;

    public void mostrarResultado(){
        double media = (nota1 + nota2) / 2;
        System.out.println("A média das notas é " + media);

        if (media >= 7) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }
    }
    }



