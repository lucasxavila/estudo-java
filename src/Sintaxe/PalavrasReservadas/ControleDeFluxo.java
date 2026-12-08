package Sintaxe.PalavrasReservadas;

// As palavras reservadas são as de laranja, por exemplo: if, switch, while, etc

public class ControleDeFluxo {
    public static void main(String[] args) {
        int nota = 8;

        // Condicionais
        if (nota >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }

        // Switch tradicional
        switch (nota) {
            case 10:
                System.out.println("Nota máxima");
                break;
            default:
                System.out.println("Nota regular");
        }

        // Laços de repetição (for, while, do-while)
        for (int i = 0; i < 5; i++) {
            if (i == 2) continue; // Pula o 2
            if (i == 4) break;    // Interrompe o laço no 4
            System.out.println("for: " + i);
        }

        int contador = 0;

        do {
            contador--;
            System.out.println("do-while: " + contador);
        } while (contador > 0);

        while (contador < 2) {
            contador++;
            System.out.println("while: " + contador);
        }

        System.out.println("Dobro: " + dobrar(5));
    }

    static int dobrar(int valor) {
        return valor * 2; // Retorna o resultado do método
    }
}
