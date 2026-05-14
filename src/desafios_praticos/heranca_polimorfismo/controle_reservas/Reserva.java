package desafios_praticos.heranca_polimorfismo.controle_reservas;

public class Reserva {
    public void reservar(){
        System.out.println("Reserva realizada");
    }

    public void reservar(String data){
        System.out.println("Reserva feita para o dia " + data);
    }

    public void reservar(String data, int pessoas){
        System.out.println("Reserva feita para o dia " + data + " para " + pessoas + " pessoas");
    }
}
