package desafios_praticos.datetime;

import javax.swing.text.DateFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataVencimentoAdiantada {
    public static void main(String[] args) {

        LocalDate dataVencimento = LocalDate.of(2026, 3, 20);

        int mesesAdiantados = 1;
        LocalDate dataVencimentoAdiantada = dataVencimento.plusMonths(mesesAdiantados);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String dataFormatada = dataVencimentoAdiantada.format(formatter);

        System.out.println( dataFormatada);

    }
}
