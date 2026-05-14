package desafios_praticos.datetime;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ConverterHorario {
    public static void main(String[] args) {

        ZonedDateTime horarioSistema = ZonedDateTime.now();
        ZonedDateTime horarioSydney = horarioSistema.withZoneSameInstant(ZoneId.of("Australia/Sydney"));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        String horarioSistemaFormatado = horarioSistema.format(formatter);
        String horarioSydneyFormatado = horarioSydney.format(formatter);

        System.out.println("Horário Sistema: " + horarioSistemaFormatado);
        System.out.println("Horário Sydney " + horarioSydneyFormatado);

    }
}
