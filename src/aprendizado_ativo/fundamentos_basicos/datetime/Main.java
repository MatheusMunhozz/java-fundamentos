package aprendizado_ativo.fundamentos_basicos.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {

        /*
         * LocalDate: representa apenas uma data (dia, mês, ano), sem horário.
         * LocalDate.now() obtém a data atual do sistema.
         * LocalDate.of(ano, mes, dia) cria uma data específica.
         * Métodos plusDays(), plusMonths(), plusYears() adicionam tempo e retornam
         * um novo objeto (datas são imutáveis).
         */
        LocalDate dataCompra = LocalDate.now();
        LocalDate dataPrimeiraParcela = LocalDate.of(2026, 5, 15);
        LocalDate dataSegundaParcela = dataPrimeiraParcela.plusDays(30);

        // Exibe as datas no formato ISO (yyyy-MM-dd), padrão do LocalDate.
        System.out.println(dataCompra);
        System.out.println(dataPrimeiraParcela);
        System.out.println(dataSegundaParcela);

        /*
         * DateTimeFormatter: define um formato personalizado para exibir a data.
         * ofPattern("dd/MM/yyyy") define o padrão brasileiro: dia/mês/ano.
         * O método format() aplica esse formato e retorna uma String.
         */
        DateTimeFormatter formata = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(dataCompra.format(formata));

        /*
         * ZonedDateTime: representa data e hora COM fuso horário.
         * ZonedDateTime.now() obtém o momento atual com o fuso do sistema.
         * withZoneSameInstant() converte para outro fuso mantendo o mesmo instante
         * (a mesma hora mundial). ZoneId.of("America/New_York") especifica o fuso.
         */
        ZonedDateTime dataConclusaoCompra = ZonedDateTime.now();
        System.out.println(dataConclusaoCompra);

        ZonedDateTime dataConclusaoCompraNy = dataConclusaoCompra
                .withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println(dataConclusaoCompraNy);

        /*
         * LocalTime: representa apenas um horário (hora, minuto, segundo).
         * LocalTime.of(hora, minuto) cria um horário específico.
         */
        LocalTime inicio = LocalTime.of(9, 0);
        LocalTime fim = LocalTime.of(17, 30);

        /*
         * Duration: representa uma duração entre dois horários.
         * Duration.between(inicio, fim) calcula a diferença exata.
         * toHours() retorna a parte inteira das horas.
         * toMinutesPart() retorna os minutos restantes.
         */
        Duration duracao = Duration.between(inicio, fim);
        System.out.println("Duração do expediente: " + duracao.toHours()
                + " horas" + " e " + duracao.toMinutesPart() + " minutos.");

        /*
         * LocalDate.parse(): converte uma String no formato ISO (yyyy-MM-dd) em LocalDate.
         * ChronoUnit.DAYS.between(): calcula o número TOTAL de dias entre duas datas.
         * Retorna um long (inteiro longo).
         */
        LocalDate dataPagamento = LocalDate.parse("2026-07-30");
        long dif = ChronoUnit.DAYS.between(dataCompra, dataPagamento);
        System.out.println("Diferença de " + dif + " dias.");
    }
}