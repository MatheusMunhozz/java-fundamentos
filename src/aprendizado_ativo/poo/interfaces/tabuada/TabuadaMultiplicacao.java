package aprendizado_ativo.poo.interfaces.tabuada;

// IMPLEMENTS: esta classe "assina o contrato" da interface Tabuada.
// Isso a obriga a ter o método mostrarTabuada(int numero).
public class TabuadaMultiplicacao implements Tabuada {

    // @Override: indica que este método está cumprindo o contrato da interface.
    // A lógica real da tabuada (o "como") é definida aqui.
    @Override
    public void mostrarTabuada(int numero) {
        System.out.println("tabuada.Tabuada de multiplicação do " + numero + ":");

        // Loop for: executa 10 vezes (de 1 a 10).
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
    }
}