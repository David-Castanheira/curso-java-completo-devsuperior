import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        LocalDate d01 = LocalDate.now();
        LocalDateTime d02 = LocalDateTime.now();
        Instant d03 = Instant.now(); // Padrão GMT (UTC) com fuso-horário

        LocalDate d04 = LocalDate.parse("2024-12-23");
        LocalDateTime d05 = LocalDateTime.parse("2024-12-23T21:54:30");
        Instant d06 = Instant.parse("2024-12-23T21:54:30Z");

        Instant d07 = Instant.parse("2024-12-23T21:54:30-03:00"); // Com fuso-horário

        LocalDate d08 = LocalDate.parse("22/12/2024", fmt1); // Especificar formato de data customizado
        LocalDateTime d09 = LocalDateTime.parse("21/12/2024 01:30", fmt2); // Especificar formato de data customizado com hora

        LocalDate d10 = LocalDate.of(2023, 12, 20); // Criar data específica separadamente
        LocalDateTime d11 = LocalDateTime.of(2023, 12, 19, 1, 30); // Criar data e hora específica separadamente

        System.out.println("LocalDate = " + d01);
        System.out.println("LocalDateTime = " + d02);
        System.out.println("Instant = " + d03);
        System.out.println("LocalDate (padrão ISO) = " + d04);
        System.out.println("LocalDateTime (padrão ISO) = " + d05);
        System.out.println("Instant (padrão ISO) = " + d06);
        System.out.println("Instant (com fuso-horário) = " + d07);
        System.out.println("LocalDate (formato customizado) = " + d08);
        System.out.println("LocalDateTime (formato customizado) = " + d09);
        System.out.println("LocalDate (data específica) = " + d10);
        System.out.println("LocalDateTime (data e hora específicas) = " + d11);

    }
}