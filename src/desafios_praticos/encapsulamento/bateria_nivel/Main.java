package desafios_praticos.encapsulamento.bateria_nivel;

public class Main {
    public static void main(String[] args) {
        Bateria bateria = new Bateria();

        bateria.setNivel(85);
        System.out.println("Status: " + bateria.exibirStatus());
    }
}
