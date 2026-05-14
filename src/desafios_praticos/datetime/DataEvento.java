package desafios_praticos.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataEvento {
    public static void main(String[] args) {

        LocalDate dataEvento = LocalDate.of(2026 , 5, 1);

        LocalDate dataAtual = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String dataEventoFormatada = dataEvento.format(formatter);
        String dataAtualFormatada = dataAtual.format(formatter);
        System.out.println(dataEventoFormatada);
        System.out.println(dataAtualFormatada);


        if (dataEvento.isAfter(dataAtual)){
            System.out.println("O envento ainda não ocorreu ocorrera no dia " + dataEventoFormatada);
        }else{
            System.out.println("O evento já ocorreu.");
        }

    }
}
