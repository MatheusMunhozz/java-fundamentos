package desafios_praticos.datetime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataAvisoVencimento {
    public static void main(String[] args) {

        LocalDate dataVencimento = LocalDate.of(2026, 3,30);
        int antecedenciaDias = 5;

        LocalDate dataLembrete = dataVencimento.minusDays(5);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String dataLembreteFormatada = dataLembrete.format(formatter);

    System.out.println("Data do lembrete: " + dataLembreteFormatada);
    }
}
