package Operadores.Aritmeticos;

// Operadores aritméticos retornam números (inteiros / decimais)

public class Aritmeticos {
    public static void main(String[] args) {
        double soma = 10.5 + 15.7; // ADIÇÃO (+)
        int subtracao = 113 - 25; // SUBTRAÇÃO (-)
        int multiplicacao = 20 * 7; // MULTIPLICAÇÃO (*)
        int divisao = 15 / 3; // DIVISÃO (/)
        int modulo = 18 % 3; // RESTO DA DIVISÃO (%)
        double resultado = (10 * 7) + (20 / 4); // COMBINAÇÕES

        // Atribuição abreviada de aritméticos
        int n1 = 10;
        int n2 = 5;

        n2 = n2 + n1;
        // ou
        n2 += n1; // Serve para os outros operadores aritméticos também
    }
}
