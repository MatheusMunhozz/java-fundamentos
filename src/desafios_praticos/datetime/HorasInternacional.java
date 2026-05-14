package desafios_praticos.datetime;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class HorasInternacional {
    public static void main(String[] args) {

        ZonedDateTime horarioTokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        String horaFormatada = horarioTokyo.format(formatter);

        System.out.println("Horário atual em Tóquio: " + horaFormatada);

    }
}
