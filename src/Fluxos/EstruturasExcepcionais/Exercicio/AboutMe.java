package Fluxos.EstruturasExcepcionais.Exercicio;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class AboutMe {
    public static void main(String[] args) {
        // criando o objeto scanner
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.println("Digite seu nome");
            String nome = scanner.next();

            System.out.println("Digite seu sobrenome");
            String sobrenome = scanner.next();

            System.out.println("Digite sua idade");
            int idade = scanner.nextInt();

            System.out.println("Digite sua altura");
            double altura = scanner.nextDouble();

            // imprimindo os dados obtidos pelo usuário
            System.out.println(" ");
            System.out.println("Olá, me chamo " + nome.toUpperCase() + " " + sobrenome);
            System.out.println("Tenho " + idade + " anos");
            System.out.println("Minha altura é " + altura + "m ");
        } catch (InputMismatchException ex) {
            System.err.println("A altura deve ser digitada no padrão americano: 0.00 e a idade deve ser um número inteiro, sem letras");
        } catch (Exception ex) {
            System.err.println("Erro inesperado: " + ex.getClass().getSimpleName());
        }
    }
}

/*
    # Obs: Nunca deixe um catch vazio (isso é chamado de engolir a exceção, porque esconde o bug).
*/

/*
    # Exemplo com altura:

    System.out.println("Digite sua altura");
    double altura = 0;
    try {
        altura = scanner.nextDouble();
    } catch (InputMismatchException e) {
        System.err.println("A altura deve ser digitada no padrão americano: 0.00");
    }
*/

/*
    # Sem Tratamento

    package Fluxos.EstruturasExcepcionais.Exercicio;

    import java.util.Locale;
    import java.util.Scanner;

    public class AboutMe {
        public static void main(String[] args) {
            // criando o objeto scanner
            Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

            System.out.println("Digite seu nome");
            String nome = scanner.next();

            System.out.println("Digite seu sobrenome");
            String sobrenome = scanner.next();

            System.out.println("Digite sua idade");
            int idade = scanner.nextInt();

            System.out.println("Digite sua altura");
            double altura = scanner.nextDouble();

            // imprimindo os dados obtidos pelo usuário
            System.out.println("Olá, me chamo " + nome.toUpperCase() + " " + sobrenome);
            System.out.println("Tenho " + idade + " anos");
            System.out.println("Minha altura é " + altura + "cm ");
            scanner.close();
        }
    }
*/
