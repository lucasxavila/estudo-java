package JavaTime;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LocalTimeSample {
    public static void main(String[] args) {
        // Instanciação
        LocalTime horaAtual = LocalTime.now();
        LocalTime horaMinutoSegundoEspecifico = LocalTime.of(13,21,42); // 13:21:42
        LocalTime horaMinutoEspecifico = LocalTime.of(13,21); // 13:21
        LocalTime horaDeUmaString = LocalTime.parse("13:21:42");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmmss");
        LocalTime horaDeUmaStringDespadronizada = LocalTime.parse("132142", formatter);

        System.out.println(horaAtual);
        System.out.println(horaMinutoSegundoEspecifico);
        System.out.println(horaMinutoEspecifico);
        System.out.println(horaDeUmaString);
        System.out.println(horaDeUmaStringDespadronizada);

        // Manipulação
        LocalTime horaAtual1 = LocalTime.now();
        LocalTime horaAtualMais30Minutos = horaAtual1.plusMinutes(30);
        LocalTime horaAtualMenos2Horas = horaAtual1.minusHours(2);

        System.out.println(horaAtual1);
        System.out.println(horaAtualMais30Minutos);
        System.out.println(horaAtualMenos2Horas);

        // Comparação
        LocalTime horaAtual2 = LocalTime.now();
        LocalTime horaAtualMenos2Horas1 = horaAtual2.minusHours(2);
        boolean passado = horaAtual2.isBefore(horaAtualMenos2Horas1);
        System.out.println(passado);

        // Formatação
        LocalTime hora = LocalTime.of(13,21,42);
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("ss-mm-HH");
        String horaFormatada = hora.format(formatter1);
        System.out.println(horaFormatada); //42-21-13
    }
}
