/**
 * Uso dos métodos para lidar com data-hora.
 */

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault());
        DateTimeFormatter fmt4 = DateTimeFormatter.ISO_DATE_TIME;
        DateTimeFormatter fmt5 = DateTimeFormatter.ISO_INSTANT;

        LocalDate d01 = LocalDate.now();
        LocalDateTime d02 = LocalDateTime.now();
        Instant d03 = Instant.now(); // Padrão GMT (UTC) com fuso-horário

        LocalDate d04 = LocalDate.parse("2024-12-23");
        LocalDateTime d05 = LocalDateTime.parse("2024-12-23T21:54:30");
        Instant d06 = Instant.parse("2024-12-23T18:45:00Z");

        Instant d07 = Instant.parse("2024-12-23T21:54:30-03:00"); // Com fuso-horário

        LocalDate d08 = LocalDate.parse("22/12/2024", fmt1); // Especificar formato de data customizado
        LocalDateTime d09 = LocalDateTime.parse("21/12/2024 01:30", fmt2); // Especificar formato de data customizado com hora

        LocalDate d10 = LocalDate.of(2023, 12, 20); // Criar data específica separadamente
        LocalDateTime d11 = LocalDateTime.of(2023, 12, 19, 1, 30); // Criar data e hora específica separadamente

        System.out.println("LocalDate = " + d01);
        System.out.println("LocalDateTime = " + d02);
        System.out.println("Instant = " + d03);
        System.out.println("LocalDate (padrão ISO 8601) = " + d04);
        System.out.println("LocalDateTime (padrão ISO 8601) = " + d05);
        System.out.println("Instant (padrão ISO 8601) = " + d06);
        System.out.println("Instant (com fuso-horário) = " + d07);
        System.out.println("LocalDate (formato customizado) = " + d08);

        System.out.println("DateTimeFormatter = " + d08.format(fmt1));
        // ou System.out.println("DateTimeFormatter = " + fmt1.format(d08));
        // ou até System.out.println("DateTimeFormatter = " + d08.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("LocalDateTime (formato customizado) = " + d09);

        System.out.println("DateTimeFormatter = " + d09.format(fmt2));
        // ou System.out.println("DateTimeFormatter = " + fmt2.format(d09));
        //ou até System.out.println("DateTimeFormatter = " + d09.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        System.out.println("Instant com DateTimeFormatter = " + fmt3.format(d06));

        System.out.println("DateTimeFormatter com ISO_DATE_TIME = " + d05.format(fmt4));

        System.out.println("Instant com ISO_INSTANT = " + fmt5.format(d06)); // É o mesmo que utilizar a função toString()

        System.out.println("LocalDate (data específica) = " + d10);
        System.out.println("LocalDateTime (data e hora específicas) = " + d11);

        LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault()); // Converte Instant para LocalDate com fuso-horário do sistema
        System.out.println("LocalDate de Instant com fuso-horário do sistema = " + r1);

        LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Asia/Tokyo"));
        System.out.println("LocalDate de Instant com fuso-horário de Tóquio = " + r2);

        LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.of("America/Sao_Paulo"));
        System.out.println("LocalDateTime de Instant com fuso-horário de São Paulo = " + r3);

        LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Asia/Seoul"));
        System.out.println("LocalDateTime de Instant com fuso-horário de Seul = " + r4);

        System.out.println("d04 dia = " + d04.getDayOfMonth());
        System.out.println("d04 mês = " + d04.getMonthValue());
        System.out.println("d04 ano = " + d04.getYear());

        System.out.println("d05 hora = " + d05.getHour());
        System.out.println("d05 minuto = " + d05.getMinute());
        System.out.println("d05 segundo = " + d05.getSecond());

    }
}