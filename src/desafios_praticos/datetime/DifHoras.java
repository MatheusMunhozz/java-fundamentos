package desafios_praticos.datetime;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class DifHoras {
    public static void main(String[] args) {

        LocalTime horaInicio = LocalTime.of(14, 30);
        LocalTime horaFim = LocalTime.of(16, 45);

        Duration duracao = Duration.between(horaInicio, horaFim);

        System.out.println("Diferença de tempo: " + duracao.toHours() + " horas e " + duracao.toMinutesPart() + " minutos");

    }
}
