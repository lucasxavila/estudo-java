package JavaTime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class JavaTimeTransform {
    public static void main(String[] args) {
        // Converter LocalDateTime para LocalDate
        LocalDateTime dataHora = LocalDateTime.of(2023, 1, 24, 16,31,27);
        LocalDate apenasData = dataHora.toLocalDate();
        System.out.println(apenasData);

        // Converter LocalDate para LocalDateTime
        LocalDate localDate = LocalDate.now();
        LocalDateTime dataHora1 = localDate.atTime(20, 0);
        System.out.println(dataHora1);
    }
}
