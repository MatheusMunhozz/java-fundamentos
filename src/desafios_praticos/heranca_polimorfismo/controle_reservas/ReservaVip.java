package desafios_praticos.heranca_polimorfismo.controle_reservas;

public class ReservaVip extends Reserva {
    @Override
    public void reservar(){
        System.out.println("Reserva VIP confirmada com atendimento exclusivo");
    }
}
