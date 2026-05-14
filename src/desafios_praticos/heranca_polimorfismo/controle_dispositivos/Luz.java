package desafios_praticos.heranca_polimorfismo.controle_dispositivos;

public class Luz implements Controlavel{
    private boolean ligado;
    private boolean desligado;

    @Override
    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("Luz ligada.");
        } else {
            System.out.println("Luz já está ligada.");
        }
    }

    @Override
    public void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println("Luz desligada.");
        } else {
            System.out.println("Luz já está desligada.");
        }
    }
}
