package JavaTime;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class LocalDateSample {
    public static void main(String[] args) {
        // Data atual
        LocalDate dataAtual = LocalDate.now();
        System.out.println(dataAtual);

        // Data pré definida
        LocalDate dataNascimento = LocalDate.of(2002, 3, 5);
        System.out.println(dataNascimento);

        // Converter String para data
        String stringData = "2023-01-17";
        LocalDate dataConcreta = LocalDate.parse(stringData);
        System.out.println(dataConcreta);

        // Converter String em formato diferente para data
        String stringDataBr = "17/01/2023";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataConcreta1 = LocalDate.parse(stringDataBr, formatter);
        System.out.println(dataConcreta1);

        // Substraindo data
        LocalDate aniversarioIzabelly = LocalDate.of(2023, 4, 5);
        LocalDate novaData = aniversarioIzabelly.minusDays(7);
        System.out.println(novaData);

        // Somando data
        LocalDate aniversarioMarcos = LocalDate.of(2023, 4, 5);
        LocalDate novaData1 = aniversarioMarcos.plusDays(7);
        System.out.println(novaData1);

        // Comparando datas
        LocalDate data1 = LocalDate.of(2023, 3, 4);
        LocalDate data2 = LocalDate.of(2024, 4, 3);

        System.out.println(data2.isAfter(data1)); // data 2 está após a data 1? true
        System.out.println(data2.isBefore(data1)); // data 2 está antes que a data 1? false
        System.out.println(data2.isEqual(data1)); // data 2 é igual a data 1? false

        // Formatar a data
        LocalDate data = LocalDate.of(2023, 1, 13);
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MMM/yyyy");
        System.out.println(data); // 2023-01-13
        System.out.println(formatter1.format(data)); // 13/01/2023

        // Estilos de formatações de datas
        LocalDate data3 = LocalDate.of(2023, 1, 13);
        String dataFormatada = data3.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG)); // 13 de janeiro de 2023
        System.out.println(dataFormatada);
        dataFormatada = data3.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)); // 13 de jan. de 2023
        System.out.println(dataFormatada);
        dataFormatada = data3.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)); // 13/01/2023
        System.out.println(dataFormatada);
        dataFormatada = data3.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)); // sexta-feira, 13 de janeiro de 2023
        System.out.println(dataFormatada);

        // Data para países
        LocalDate dataCountry = LocalDate.of(2021, 8, 23);
        Locale[] locales = {Locale.CANADA, Locale.US, new Locale("fi", "FI"), Locale.UK};
        for(Locale locale:locales) {
            String dataFormatada1 = dataCountry.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(locale));
            System.out.println(dataFormatada1);
        }
        // 2021-08-23
        // 8/23/21
        // 23.8.2021
        // 23/08/2021
        
        // Alguns métodos específicos
        LocalDate data4 = LocalDate.of(2021, 8, 23);
        System.out.println(data.getDayOfMonth()); // retorna o dia do mês -> 23
        System.out.println(data.getYear()); // retorna o ano -> 2023
        System.out.println(data.getMonth()); // retorna o elemento de enum java.time.Month -> AUGUST
        System.out.println(data.getMonthValue()); // retorna o número do mês entre 1-12 -> 8
    }
}
