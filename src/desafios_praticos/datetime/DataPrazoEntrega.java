package desafios_praticos.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataPrazoEntrega {
    public static void main(String[] args) {

        LocalDate dataInicio = LocalDate.now();
        int prazoDias = 15;
        LocalDate dataEntrega = dataInicio.plusDays(prazoDias);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String dataFormatada = dataEntrega.format(formatter);

        System.out.println("Data de entrega: " + dataFormatada);

        //Também da certo da maneira  abaixo.
        /*LocalDate dataInicio = LocalDate.of(2026, 3, 15);
        LocalDate dataPrazoDeEntrega = LocalDate.of(2026,3,30);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String dataPrazoFormatada = dataPrazoDeEntrega.format(formatter);

        System.out.println("Data de entrega: " + dataPrazoFormatada);*/


    }
}
